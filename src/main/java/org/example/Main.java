package org.example;

import picocli.CommandLine;
import picocli.CommandLine.Command;

import java.util.List;

import static picocli.CommandLine.*;

@Command(name = "sort", version = "sort 1.0.0" , mixinStandardHelpOptions = true)
public class Main implements Runnable {

    public static void main(String[] args) {
        int exitCode = new CommandLine(new Main()).execute(args);
        System.exit(exitCode);
        }

    @Option(names = {"-o", "--output"}, description = "set an output path")
    String outputPath = "";

    @Option(names = {"-p", "--prefix"}, description = "set a prefix to output files")
    String prefix = "";

    @Option(names = {"-a", "--append"}, description = "add files to sorting without deleting previous outputs")
    boolean append = false;

    @Option(names = {"-s", "--short"}, description = "show short stats")
    boolean showShortStats = false;

    @Option(names = {"-f", "--full"}, description = "show full stats")
    boolean showFullStats = false;

    @Parameters(paramLabel = "<path>", description = "path to input files")
    List<String> inputFiles;

    @Override
    public void run() {
        System.out.println(inputFiles);
    }
}