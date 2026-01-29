package com.spreadsheet.cli;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.ExitCodeGenerator;
import org.springframework.stereotype.Component;
import picocli.CommandLine;
import picocli.CommandLine.*;

@Component
@RequiredArgsConstructor
public class IssueTrackerCLI implements CommandLineRunner, ExitCodeGenerator {
    private final IssueTrackerCommand issueTrackerCommand;
    private final IFactory factory;
    private int exitCode;

    @Override
    public void run(String... args) throws Exception {
        exitCode = new CommandLine(issueTrackerCommand, factory).execute(args);
    }

    @Override
    public int getExitCode() {
        return exitCode;
    }
}
