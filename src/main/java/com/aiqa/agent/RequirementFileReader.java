package com.aiqa.agent;

import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class RequirementFileReader {

    /*
     * OLD APPROACH:
     * We were printing the content directly.
     * The method returned void, so other classes
     * could not use the extracted requirement data.
     *
     * public void readAllRequirementFiles() throws IOException {
     *
     *     Path folder = Path.of("src/main/resources/requirements");
     *
     *     try (Stream<Path> files = Files.list(folder)) {
     *
     *         files.filter(file -> file.toString().endsWith(".txt"))
     *              .forEach(file -> {
     *                  try {
     *                      String content = Files.readString(file);
     *                      System.out.println(content);
     *                  } catch (IOException e) {
     *                      System.out.println("Unable to read file");
     *                  }
     *              });
     *     }
     * }
     */

    // IMPROVED APPROACH:
        // Return a list of Requirement objects
        public List<Requirement> readAllRequirementFiles() throws IOException {

            // Stores Requirement objects
            List<Requirement> requirements = new ArrayList<>();

            // Locate the requirements folder
            Path folder = Path.of("src/main/resources/requirements");

            // Get all files from the folder
            try (Stream<Path> files = Files.list(folder)) {

                // Select only TXT files
                files.filter(file -> file.toString().endsWith(".txt"))
                        .forEach(file -> {
                            try {
                                // Read the complete file content
                                String content = Files.readString(file);

                                // Get the source file name
                                String fileName = file.getFileName().toString();

                                // Identify the file type
                                String fileType = "TXT";

                                // Create a Requirement object
                                Requirement requirement =
                                        new Requirement(fileName, content, fileType);

                                // Add the object to our list
                                requirements.add(requirement);

                                System.out.println("Read file: " + fileName);

                            } catch (IOException e) {
                                System.out.println("Unable to read: " + file);
                            }
                        });
            }

            // Return all Requirement objects
            return requirements;
        }
    }


