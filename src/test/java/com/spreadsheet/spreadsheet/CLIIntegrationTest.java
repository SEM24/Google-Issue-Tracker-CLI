package com.spreadsheet.spreadsheet;

import com.spreadsheet.model.entity.Issue;
import com.spreadsheet.model.entity.Status;
import com.spreadsheet.service.IssueService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class CLIIntegrationTest {
    @Autowired
    private IssueService issueService;
    
    @Test
    void testCommandFlow() {
        // Всё в одной сессии - InMemory не очистится
        Issue i1 = issueService.createIssue("First bug", null);
        
        List<Issue> open = issueService.listByStatus(Status.OPEN);
        assertEquals(1, open.size());
    }
}