package com.spreadsheet.storage;

import com.google.api.services.sheets.v4.Sheets;
import com.google.api.services.sheets.v4.model.AppendValuesResponse;
import com.google.api.services.sheets.v4.model.ValueRange;
import com.spreadsheet.facade.StorageFacade;
import com.spreadsheet.model.entity.Issue;
import com.spreadsheet.model.entity.Status;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Component
@Primary
@RequiredArgsConstructor
public class GoogleSheetsStorage implements StorageFacade {
    private final Sheets sheetsService;
    @Value("${google.sheets.spreadsheet-id}")
    private String spreadSheetId;
    @Value("${google.sheets.range}")
    private String sheetName;

    @Override
    public Issue createIssue(Issue issue) {
        try {
            modifyRow(issue);
            return issue;
        } catch (IOException e) {
            System.err.println("ERROR: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to create issue in Google Sheets", e);
        }
    }

    @Override
    public void updateIssue(Issue issue, Status status) {
        issue.setUpdatedAt(LocalDateTime.now());
        issue.setStatus(status);
        try {
            modifyRow(issue);
        } catch (IOException e) {
            System.err.println("ERROR: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to create issue in Google Sheets", e);
        }
        //update issue like create
    }

    private void modifyRow(Issue issue) throws IOException {
        List<Object> row = issueToRow(issue);
        List<List<Object>> values = List.of(row);
        ValueRange body = new ValueRange().setValues(values);

        AppendValuesResponse response = sheetsService.spreadsheets().values()
                .append(spreadSheetId, sheetName, body)
                .setValueInputOption("RAW")
                .execute();

        System.out.println("Response: " + response.getUpdates());
        System.out.println("Updated range: " + response.getUpdates().getUpdatedRange());
    }

    @Override
    public Issue findById(String id) {
        try {
            return getRows().stream()
                    //Skip title
                    .skip(1)
                    .map(this::rowToIssue)
                    .filter(issue -> id.equals(issue.getId()))
                    .findFirst().orElse(null);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Issue> listIssuesByStatus(Status status) {
        try {
            return getRows().stream()
                    //Skip title
                    .skip(1)
                    .map(this::rowToIssue)
                    .filter(issue -> issue.getStatus().equals(status))
                    .toList();
        } catch (Exception e) {
            throw new RuntimeException("Failed to read issues from Google Sheets", e);
        }
    }

    @Override
    public List<Issue> findAll() {
        try {
            return getRows().stream()
                    //Skip title
                    .skip(1)
                    .map(this::rowToIssue)
                    .toList();
        } catch (IOException e) {
            throw new RuntimeException("Failed to read issues from Google Sheets", e);
        }
    }

    private List<List<Object>> getRows() throws IOException {
        ValueRange response = sheetsService.spreadsheets()
                .values().get(spreadSheetId, sheetName).execute();
        return response.getValues() != null ? response.getValues() : Collections.emptyList();
    }

    private Issue rowToIssue(List<Object> row) {
        if (row.size() < 6) {
            throw new IllegalArgumentException("Invalid row format");
        }
        Issue issue = new Issue();
        issue.setId(row.get(0).toString());
        issue.setDescription(row.get(1).toString());
        String parentId = row.get(2).toString();
        issue.setParentId(parentId.isEmpty() ? null : parentId);
        issue.setStatus(Status.valueOf(row.get(3).toString()));
        issue.setCreatedAt(LocalDateTime.parse(row.get(4).toString()));
        String updatedAt = row.get(5).toString();
        issue.setUpdatedAt(updatedAt.isEmpty() ? null : LocalDateTime.parse(updatedAt));
        return issue;
    }

    private List<Object> issueToRow(Issue issue) {
        return Arrays.asList(
                issue.getId(),
                issue.getDescription(),
                issue.getParentId() != null ? issue.getParentId() : "",
                issue.getStatus().toString(),
                issue.getCreatedAt().toString(),
                issue.getUpdatedAt() != null ? issue.getUpdatedAt().toString() : ""
        );
    }
}
