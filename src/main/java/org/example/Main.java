package org.example;

import picocli.CommandLine;
import picocli.CommandLine.Command;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.*;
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
                }
                catch (NumberFormatException e) {
                    System.out.println(e.getMessage() + " could not be converted to Integer \n");
                }

                try {
                    floats.add(Float.valueOf(line));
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

        if (!outputPath.isEmpty()) {
            createDirectory(outputPath);
        }

        if (!append) {

            List<String> names = List.of("strings", "integers", "floats");

            for (String name : names) {
                try {
                    Path path = Paths.get(outputPath + prefix + name + ".txt");
                    Files.delete(path); // Throws exception if file does not exist
                    System.out.println("File deleted successfully.");
                } catch (NoSuchFileException e) {
                    System.err.println("File not found: " + e.getFile());
                } catch (DirectoryNotEmptyException e) {
                    System.err.println("Can't delete, directory is not empty.");
                } catch (Exception e) {
                    System.err.println("Failed to delete file: " + e.getMessage());
                }
            }

        }

        for (Integer integer : integers) {
            writeToFile(outputPath + prefix + "integers.txt", String.valueOf(integer) + "\n");
        }
        for (Float single : floats) {
            writeToFile(outputPath + prefix + "floats.txt", String.valueOf(single) + "\n");
        }
        for (String line: strings) {
            writeToFile(outputPath + prefix + "strings.txt", line + "\n");
        }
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

    public void writeToFile(String path, String data) {
        try {
            Files.write(
                    Paths.get(path),
                    data.getBytes(java.nio.charset.StandardCharsets.UTF_8),
                    StandardOpenOption.CREATE,   // Create file if missing
                    StandardOpenOption.APPEND    // Append instead of overwrite
            );
        } catch (IOException e) {
            System.err.println("Error writing to file " + path + ": " + e.getMessage());
        }
    }

    public void createDirectory(String path) {
        try {
            Files.createDirectories(Paths.get(path));
        } catch (IOException e) {
            System.err.println("Error creating directory " + path + ": " + e.getMessage());
        }
    }
}