package com.spreadsheet.cli;

import com.spreadsheet.model.entity.Status;
import com.spreadsheet.service.IssueService;
import org.springframework.stereotype.Component;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

import java.util.concurrent.Callable;

@Component
@Command(name = "list", description = "List issues by status")
public class ListCommand implements Callable<Integer> {
    private final IssueService issueService;

    public ListCommand(IssueService issueService) {
        this.issueService = issueService;
    }

    @Option(names = {"--status", "-s"}, required = true, description = "Issue status")
    private Status status;

    @Override
    public Integer call() throws Exception {
        try {
            int issue = issueService.listByStatus(status).size();
            System.out.printf("Issues with status %s :%s ", status, issue);
            return 0;
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            return 1;
        }
    }
}
