package classes;

import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;

public class OutputFileManager implements Runnable {
    private String textFileName = "vacation.txt";

    public OutputFileManager(String textFileName) {
        this.textFileName = textFileName;
    }

    @Override
    public void run() {
        System.out.println("Writing started.\n");
        try (Writer writer = new FileWriter(textFileName)) {
            writer.write("Jacket\n");
            writer.write("Shoes\n");
            writer.write("Towel\n");
            writer.write("Watch\n");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

