/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bo;
import java.util.ArrayList;
import java.util.List;
import fileio.CsvFileHandler;
import models.Mountain;

public class MountainList {
    private List<Mountain> list = new ArrayList<>(); 
    private String pathFile;

    public MountainList(String pathFile) {
        this.pathFile = pathFile;
        // Luồng: Vừa khởi tạo là tự động gọi tầng fileio để đọc dữ liệu từ ổ cứng lên RAM
        CsvFileHandler.readMountainFile(this.list, this.pathFile); 
    }

    // Luồng: Controller gọi hàm này để in danh sách ra View
    public void displayList() {
        System.out.println("--- Mountain List ---");
        for (Mountain m : list) {
            System.out.println(m);
        }
    }

    // Luồng: Controller nhập mã núi -> Gọi hàm này check xem núi có tồn tại không
    public Mountain searchById(String mountainCode) {
        for (Mountain m : list) {
            // So sánh không phân biệt hoa thường
            if (m.getMountainCode().equalsIgnoreCase(mountainCode)) return m; 
        }
        return null; // Trả về null nếu không tìm thấy
    }
}
