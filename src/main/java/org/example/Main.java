package org.example;

import com.opencsv.CSVParser;
import com.opencsv.CSVParserBuilder;
import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String csvFile = "data.csv";  // Make sure this path is correct
        String newCsvFile = "";

        try (
                InputStream inputStream = Main.class.getClassLoader().getResourceAsStream(csvFile);
                BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))
        ) {
            if (inputStream == null) {
                System.err.println("❌ Could not load file: " + csvFile);
                return;
            }

            CSVReader csvReader = new CSVReaderBuilder(reader)
                    .withCSVParser(new CSVParserBuilder()
                            .withSeparator(',')
                    //        .withQuoteChar('"')
                            .build())
                    .build();

            String[] columns;
            while ((columns = csvReader.readNext()) != null) {
                for (int i = 0; i < columns.length; i++) {
                    String str = "\"" + columns[i] + "\"";
                    if (i < columns.length - 1) { // not last element
                        str += ",";
                    }
                    newCsvFile = newCsvFile.concat(str);
                }
                newCsvFile = newCsvFile.concat("\n");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        newCsvFile = newCsvFile.replace("^",",");
        newCsvFile = newCsvFile.replace("\"TRUE\"", "True");
        newCsvFile = newCsvFile.replace("\"FALSE\"", "False");


        try (Writer writer = new OutputStreamWriter(new FileOutputStream("output.csv"), StandardCharsets.UTF_8)) {
            writer.write(newCsvFile);
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println("✅ CSV written to output.csv in UTF-8 encoding.");

    //    System.out.println(newCsvFile);
    }
}

