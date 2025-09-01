package org.example;

import picocli.CommandLine;
import picocli.CommandLine.Command;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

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

        List<String> lines = new ArrayList<>();
        List<Integer> integers = new ArrayList<>();
        List<Float>  floats = new ArrayList<>();
        List<String> strings = new ArrayList<>();

        for (String inputFile : inputFiles) {
            lines = getDataFromFile(inputFile);
            System.out.println(lines);

            for (String line : lines) {
                try {
                    integers.add(Integer.valueOf(line));
//                    lines.remove(line);
                }
                catch (NumberFormatException e) {
                    System.out.println(e.getMessage() + " could not be converted to Integer \n");
                }

                try {
                    floats.add(Float.valueOf(line));
//                    lines.remove(line);
                }
                catch (NumberFormatException e) {
                    strings.add(line);
                    System.out.println(e.getMessage() + " could not be converted to Float \n");
                }
            }
        }
        System.out.println(strings);
        System.out.println(integers);
        System.out.println(floats);
    }

    public List<String> getDataFromFile(String path) {
        List<String> lines = null;
        try {
            lines = Files.readAllLines(Paths.get(path));
        } catch (IOException e) {
            e.printStackTrace();
        }

        return lines;
    }
}