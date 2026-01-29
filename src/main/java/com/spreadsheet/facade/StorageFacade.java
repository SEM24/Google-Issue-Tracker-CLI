package com.spreadsheet.facade;

import com.spreadsheet.model.entity.Issue;
import com.spreadsheet.model.entity.Status;

import java.util.List;

public interface StorageFacade {
    Issue createIssue(Issue issue);

    void updateIssue(Issue issue, Status status);

    Issue findById(String id);

    List<Issue> findAll();

    List<Issue> listIssuesByStatus(Status status);
}
