package com.spreadsheet.cli;

import org.springframework.stereotype.Component;
import picocli.CommandLine;

import java.util.concurrent.Callable;

@Component
@CommandLine.Command(
        name = "issue-tracker",
        mixinStandardHelpOptions = true,
        subcommands = {CreateCommand.class, UpdateCommand.class, ListCommand.class}
)
public class IssueTrackerCommand implements Callable<Integer> {
    @Override
    public Integer call() throws Exception {
        System.out.println("Use: create, update or list command");
        return 0;
    }
}
