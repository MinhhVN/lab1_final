/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fileio;
import java.io.*;
import java.util.List;
import models.Student;

// Luồng: Khi Controller ra lệnh Save -> StudentList đẩy cái mảng list xuống class này -> Class này ghi đè xuống file .dat
public class DatFileHandler {
    public static boolean saveToFile(List<Student> list, String path) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path))) {
            for (Student s : list) {
                oos.writeObject(s); // Ghi từng sinh viên xuống file nhị phân
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean readFromFile(List<Student> list, String path) {
        File f = new File(path);
        if (!f.exists()) return false;
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(path))) {
            while (true) {
                try {
                    Student s = (Student) ois.readObject(); // Kéo từng object từ file lên
                    list.add(s); // Thêm vào mảng
                } catch (EOFException e) {
                    break; // EOFException báo hiệu đã đọc đến cuối file, thoát vòng lặp
                }
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
