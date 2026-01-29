package com.spreadsheet.storage;

import com.spreadsheet.facade.StorageFacade;
import com.spreadsheet.model.entity.Issue;
import com.spreadsheet.model.entity.Status;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class InMemoryStorage implements StorageFacade {
    private final Map<String, Issue> storage = new HashMap<>();

    @Override
    public Issue createIssue(Issue issue) {
        storage.put(issue.getId(), issue);
        return issue;
    }

    @Override
    public void updateIssue(Issue issue, Status status) {
        issue.setUpdatedAt(LocalDateTime.now());
        issue.setStatus(status);
    }

    @Override
    public Issue findById(String id) {
        return storage.get(id);
    }
    @Override
    public List<Issue> findAll() {
        return storage.values().stream().toList();
    }
    @Override
    public List<Issue> listIssuesByStatus(Status status) {
        return storage.values().stream()
                .filter(issue -> issue.getStatus() == status)
                .toList();
    }
}
