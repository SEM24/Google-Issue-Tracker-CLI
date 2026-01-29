package com.spreadsheet.cli;

import com.spreadsheet.model.entity.Status;
import com.spreadsheet.service.IssueService;
import org.springframework.stereotype.Component;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

import java.util.concurrent.Callable;

@Component
@Command(name = "update", description = "Update issue status")
public class UpdateCommand implements Callable<Integer> {
    private final IssueService issueService;

    public UpdateCommand(IssueService issueService) {
        this.issueService = issueService;
    }

    @Option(names = {"--id"}, required = true, description = "Issue ID")
    private String id;
    @Option(names = {"--status", "-s"}, description = "Issue status")
    private Status status;

    @Override
    public Integer call() throws Exception {
        try {
            issueService.updateStatus(id, status);
            System.out.println("Updated issue with id: " + id);
            return 0;
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            return 1;
        }
    }
}
