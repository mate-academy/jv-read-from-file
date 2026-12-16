package core.basesyntax;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;

public class FileWork {

    public String[] readFromFile(String fileName) {
        StringBuilder stringBuilder = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                stringBuilder.append(line).append(" ");
            }
        } catch (IOException cantReadTheFile) {
            throw new RuntimeException("Can't read file: " + fileName, cantReadTheFile);
        }
        String fullText = stringBuilder.toString();

        String[] words = fullText.toLowerCase().split("\\W+");

        StringBuilder result = new StringBuilder();
        for (String word : words) {
            if (word.startsWith("w")) {
                result.append(word).append(" ");
            }
        }

        if (result.length() == 0) {
            return new String[0];
        }
        String[] resultArray = result.toString().split(" ");
        Arrays.sort(resultArray);
        return resultArray;
    }
}
