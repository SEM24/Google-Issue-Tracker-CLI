package com.spreadsheet.service;

import com.spreadsheet.model.entity.Issue;
import com.spreadsheet.model.entity.Status;

import java.util.List;

public interface IssueService {
    Issue createIssue(String description, String parentId);

    void updateStatus(String id, Status status);

    List<Issue> listByStatus(Status status);
}
