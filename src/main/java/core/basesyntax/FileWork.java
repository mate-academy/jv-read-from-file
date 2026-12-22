package core.basesyntax;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;

public class FileWork {
    public String[] readFromFile(String fileName) {
        //write your code here
        File file = new File(fileName);
        StringBuilder stringBuilder = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            int value = reader.read();
            while (value != -1) {
                stringBuilder.append((char) value);
                value = reader.read();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        String result = stringBuilder.toString().toLowerCase();

        String[] words = result.split("[\\s\\p{Punct}]+");

        int count = 0;

        for (String array : words) {
            if (array.startsWith("w")) {
                count += 1;

            }
        }

        String[] finalArray = new String[count];
        int index = 0;

        for (String word : words) {
            if (word.startsWith("w")) {
                finalArray[index] = word;
                index++;
            }
        }
        Arrays.sort(finalArray);

        return finalArray;
    }
}
