package com.spreadsheet.spreadsheet;

import com.spreadsheet.model.entity.Issue;
import com.spreadsheet.model.entity.Status;
import com.spreadsheet.service.IssueService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class IssueServiceImplTest {
    @Autowired
    private IssueService issueService;

    @Test
    void testCreateIssue() {
        Issue i1 = issueService.createIssue("Test bug", null);
        assertNotNull(i1.getId());
        assertEquals("Test bug", i1.getDescription());
        assertEquals(Status.OPEN, i1.getStatus());
    }

    @Test
    void testCreateIssueWithParent() {
        Issue par = issueService.createIssue("Parent", null);
        Issue ch = issueService.createIssue("Child", par.getId());

        assertEquals(par.getId(), ch.getParentId());
    }

    @Test
    void testUpdateChild() {
        Issue i1 = issueService.createIssue("Test", null);
        issueService.updateStatus(i1.getId(), Status.IN_PROGRESS);

        List<Issue> list = issueService.listByStatus(Status.IN_PROGRESS);
        assertEquals(1, list.size());
    }
}
