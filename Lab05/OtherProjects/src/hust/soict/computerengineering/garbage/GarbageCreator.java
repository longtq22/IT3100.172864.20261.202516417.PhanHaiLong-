package hust.soict.computerengineering.garbage;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class GarbageCreator {
    public static void main(String[] args) {
        String filename = "C:\\Windows\\notepad.exe"; // Có thể đổi sang đường dẫn 1 file bất kỳ có sẵn trên máy (cỡ vài trăm KB - vài MB)
        byte[] inputBytes = { 0 };
        long startTime, endTime;

        try {
            inputBytes = Files.readAllBytes(Paths.get(filename));
            startTime = System.currentTimeMillis();
            String outputString = "";
            for (byte b : inputBytes) {
                outputString += (char) b;
            }
            endTime = System.currentTimeMillis();
            System.out.println("GarbageCreator time: " + (endTime - startTime) + " ms");
        } catch (IOException e) {
            System.out.println("Không tìm thấy file: " + filename);
            e.printStackTrace();
        }
    }
}