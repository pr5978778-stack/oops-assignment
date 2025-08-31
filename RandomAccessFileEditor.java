package random;
import java.io.*;
import java.util.*;

public class RandomAccessFileEditor {

    private RandomAccessFile file;
    private Map<Integer, Long> indexMap;

    public RandomAccessFileEditor(String filename) throws IOException {
        file = new RandomAccessFile(filename, "rw");
        indexMap = new LinkedHashMap<>();
        buildIndex();
    }

    private void buildIndex() throws IOException {
        file.seek(0); // Start from beginning
        long pointer = 0;
        int lineNum = 0;

        while (file.getFilePointer() < file.length()) {
            indexMap.put(lineNum, pointer);
            file.readLine(); // Move to next line
            pointer = file.getFilePointer();
            lineNum++;
        }

        System.out.println("Index built:");
        for (Map.Entry<Integer, Long> entry : indexMap.entrySet()) {
            System.out.println("Line " + entry.getKey() + " at byte " + entry.getValue());
        }
    }

    public String readLine(int lineNum) throws IOException {
        Long pos = indexMap.get(lineNum);
        if (pos == null) return "Line not found.";
        file.seek(pos);
        return file.readLine();
    }

    public void updateLine(int lineNum, String newText) throws IOException {
        Long pos = indexMap.get(lineNum);
        if (pos == null) {
            System.out.println("Line not found.");
            return;
        }
        file.seek(pos);
        file.writeBytes(newText + "\n");
    }

    public static void main(String[] args) {
        try {
            RandomAccessFileEditor editor = new RandomAccessFileEditor("data.txt");

            System.out.println("Original Line 1: " + editor.readLine(1));

            editor.updateLine(1, "This is the updated line.");

            System.out.println("Updated Line 1: " + editor.readLine(1));

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}