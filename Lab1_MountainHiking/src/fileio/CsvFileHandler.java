/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fileio;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.List;
import models.Mountain;

// Luồng: Business (MountainList) gọi class này -> Class này chui vào ổ cứng đọc File -> Bơm dữ liệu vào mảng List
public class CsvFileHandler {
    public static boolean readMountainFile(List<Mountain> list, String path) {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            boolean isFirstLine = true;
            
            // Đọc từng dòng cho đến khi hết file
            while ((line = br.readLine()) != null) {
                if (isFirstLine) { // Bỏ qua dòng tiêu đề trong file CSV
                    isFirstLine = false;
                    continue;
                }
                String[] parts = line.split(","); // Cắt chuỗi bằng dấu phẩy
                if (parts.length >= 4) {
                    list.add(new Mountain(parts[0].trim(), parts[1].trim(), parts[2].trim(), parts[3].trim()));
                }
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}