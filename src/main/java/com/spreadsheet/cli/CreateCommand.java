package com.spreadsheet.cli;

import com.spreadsheet.model.entity.Issue;
import com.spreadsheet.service.IssueService;
import org.springframework.stereotype.Component;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

import java.util.concurrent.Callable;

@Component
@Command(name = "create", description = "Create new issue")
public class CreateCommand implements Callable<Integer> {
    private final IssueService issueService;

    public CreateCommand(IssueService issueService) {
        this.issueService = issueService;
    }

    @Option(names = {"--description", "-d"}, required = true, description = "Issue description")
    private String description;
    @Option(names = {"--parent-id", "-p"}, description = "Parent issue ID")
    private String parentId;

    @Override
    public Integer call() throws Exception {
        try {
            Issue issue = issueService.createIssue(description, parentId);
            System.out.println("Created issue: " + issue.getId());
            return 0;
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            return 1;
        }
    }
}
