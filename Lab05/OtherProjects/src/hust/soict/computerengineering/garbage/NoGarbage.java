package hust.soict.computerengineering.garbage;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class NoGarbage {
    public static void main(String[] args) {
        String filename = "C:\\Windows\\notepad.exe"; // Dùng cùng file với GarbageCreator để so sánh
        byte[] inputBytes = { 0 };
        long startTime, endTime;

        try {
            inputBytes = Files.readAllBytes(Paths.get(filename));
            startTime = System.currentTimeMillis();
            StringBuilder outputStringBuilder = new StringBuilder();
            for (byte b : inputBytes) {
                outputStringBuilder.append((char) b);
            }
            endTime = System.currentTimeMillis();
            System.out.println("NoGarbage time: " + (endTime - startTime) + " ms");
        } catch (IOException e) {
            System.out.println("Không tìm thấy file: " + filename);
            e.printStackTrace();
        }
    }
}