package com.accenture.techpubs.utils;

import lombok.extern.log4j.Log4j2;
import org.springframework.util.FileSystemUtils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static java.nio.file.StandardCopyOption.REPLACE_EXISTING;

@Log4j2
public class UtilityFile {

    public static File[] readFileFolder(String inputPath) {

        // Create a File object to represent the folder
        File folder = new File(inputPath);

        File[] fileList = new File[]{};

        // Check if folder exists
        if (folder.exists() && folder.isDirectory()) {
            // Saving folder files inside the array
            fileList = folder.listFiles();

            // Printing files names in the folder
            if (fileList != null) {
                for (File file : fileList) {
                    log.info(file.getName());
                }
            }
        } else {
            log.info("Invalid folder path - folder not found");
        }
        return fileList;
    }

    public static void deleteFolders(String folderInPath, String folderOutPath) {
        //      Removing input and output folders from local
        List<String> folderDirectories = List.of(folderInPath, folderOutPath);
        deleteCustomFolders(folderDirectories);
    }

    public static void deleteCustomFolders(List<String> foldersToDelete) {
        //      Removing input and output folders from local
        for (String f : foldersToDelete) {
            File folderToDelete = new File(f);
            if (folderToDelete.exists()) {
                if (folderToDelete.isDirectory()) {
                    boolean deleted = FileSystemUtils.deleteRecursively(folderToDelete);
                    if (deleted) {
                        log.info("Folder {} removed succesfully", f);
                    } else {
                        log.info("Folder {} removal failed", f);
                    }
                } else {
                    log.info("Specified path file is not a directory - directory: {}", f);
                }
            } else {
                log.info("Folder with the specified directory doesn't exist - directory: {}", f);
            }
        }
    }

    public static void copy(Path sourcePath, Path destinationPath) throws IOException {
        Files.copy(sourcePath, destinationPath, REPLACE_EXISTING);
    }
}
