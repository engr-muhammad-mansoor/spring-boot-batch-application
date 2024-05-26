package com.accenture.techpubs.utils;

import lombok.extern.log4j.Log4j2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

@Log4j2
public class CommandLineUtil {


    public static String openTerminal(String command) {
        String message = "";
        try {
            ProcessBuilder builder = new ProcessBuilder("cmd.exe", "/c", command);
            builder.redirectErrorStream(true);

            Process p = builder.start();

            // Retrieve command logs
            BufferedReader input = new BufferedReader(new InputStreamReader(p.getInputStream()));
            String line;
            while (true) {
                line = input.readLine();
                if (line == null) {
                    break;
                }
                log.info(line);
                message = message.concat(line + "\n");
            }
        } catch (IOException e) {
            log.error(e.getMessage());
        }
        return message;
    }
}