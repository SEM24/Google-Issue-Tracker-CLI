package com.spreadsheet.service;

import com.spreadsheet.facade.StorageFacade;
import com.spreadsheet.model.entity.Issue;
import com.spreadsheet.model.entity.Status;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class IssueServiceImpl implements IssueService {
    private final StorageFacade sheetsStorage;

    @Override
    public Issue createIssue(String description, String parentId) {
        if (description == null || description.trim().isEmpty())
            throw new IllegalArgumentException("Description is empty");
        Issue issue = new Issue();
        issue.setId(generateNextId());
        issue.setDescription(description);
        if (parentId != null) {
            Issue parent = sheetsStorage.findById(parentId);
            if (parent == null) {
                throw new IllegalArgumentException("Parent issue " + parentId + " not found");
            }
            issue.setParentId(parentId);
        }
        issue.setStatus(Status.OPEN);
        issue.setCreatedAt(LocalDateTime.now());
        issue.setUpdatedAt(null);
        return sheetsStorage.createIssue(issue);
    }

    @Override
    public void updateStatus(String id, Status status) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Id can't be null.");
        }
        Issue issue = sheetsStorage.findById(id);
        if (issue == null) {
            throw new IllegalArgumentException("Issue not found");
        }
        if (status == null) {
            throw new IllegalArgumentException("Status cannot be null");
        }
        sheetsStorage.updateIssue(issue, status);
    }

    @Override
    public List<Issue> listByStatus(Status status) {
        if (status == null) {
            throw new IllegalArgumentException("Status cannot be null");
        }
        return sheetsStorage.listIssuesByStatus(status);
    }

    private String generateNextId() {
        int max = sheetsStorage.findAll().stream()
                .map(Issue::getId)
                .filter(id -> id != null && id.startsWith("AD-"))
                .mapToInt(id -> Integer.parseInt(id.substring(3))) // "AD-5" → "5"
                .max().orElse(0);
        return "AD-" + (max + 1);
    }
}
