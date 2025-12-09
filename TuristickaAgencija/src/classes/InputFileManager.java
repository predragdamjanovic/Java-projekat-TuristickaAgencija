package classes;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class InputFileManager implements Runnable {

    private String textFileName;

    public InputFileManager(String textFileName) {
        this.textFileName = textFileName;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(6000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Reading started.\n");
        StringBuilder content = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(new FileReader(textFileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
            System.out.println("Content of " + textFileName + ":");
            System.out.println(content.toString());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

