/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import bo.MountainList;
import bo.StudentList;
import java.util.Map;
import models.Mountain;
import models.Student;
import tools.Acceptable;
import tools.Inputter;
import view.Menu;

//Controller liên kết View, Model, BO, và FileIO.
public class Controller {
    // Khai báo các nhân viên dưới trướng
    private StudentList students;
    private MountainList mountains;
    private Menu menu;
    private Inputter inputter; 

    // Lúc tạo Controller là cấp phát luôn bộ nhớ và file cho nhân viên
    public Controller() {
        this.students = new StudentList("registrations.dat");
        this.mountains = new MountainList("MountainList.csv");
        this.menu = new Menu();
        this.inputter = new Inputter(); 
    }

    // Hàm vòng lặp vĩnh cửu để chạy app
    public void start() {
        while (true) {
            menu.showMenu(); // Gọi nhân viên View in Menu
            int choice = menu.getChoice(); // Lấy số người dùng nhập
            
            // Dựa vào số nhập -> Kích hoạt các luồng tương ứng
            switch (choice) {
                case 1: addNewRegistration(); break;
                case 2: updateRegistration(); break;
                case 3: students.displayList(); break;
                case 4: deleteRegistration(); break;
                case 5: searchRegistration(); break;
                case 6: filterData(); break;
                case 7: displayStatistics(); break;
                case 8: 
                    students.saveToFile(); 
                    menu.showMessage("Saved to file successfully!");
                    break;
                case 9: 
                    checkAndExit(); 
                    return; //End App
                default:
                    menu.showMessage("Invalid choice!"); // Nhập -1 hoặc 10 sẽ dính cái này ( =>1&&<=9)
            }
        }
    }

    // LUỒNG: THÊM MỚI
    private void addNewRegistration() {
        menu.showMessage("--- New Registration ---");
        
        //Dùng inputter ép nhập ID đúng chuẩn
        String id = inputter.getString("Enter ID (Ex: SE123456): ", Acceptable.STUDENT_ID_VALID);
        // 2. Hỏi BO xem ID trùng không. Trùng -> Thoát ra luôn (return)
        if (students.searchById(id) != null) {
            menu.showMessage("Student ID already exists!");
            return; 
        }

        // Nhập các cục còn lại
        String name = inputter.getString("Enter Name: ", Acceptable.NAME_VALID);
        String phone = inputter.getString("Enter Phone: ", Acceptable.PHONE_VALID);
        String email = inputter.getString("Enter Email: ", Acceptable.EMAIL_VALID);
        
        // Gọi BO núi in danh sách ra màn hình cho người ta thấy mã núi
        mountains.displayList();
        String mCode;
        while (true) { // Bắt nhập đến khi nào mã núi khớp mảng thì thôi
            mCode = inputter.getString("Enter Mountain Code: ", null);
            if (mountains.searchById(mCode) != null) break;
            menu.showMessage("Mountain code not found!");
        }

        // Yêu cầu tự gõ học phí
        double tuitionFee = inputter.getDoubleWithDefault("Enter Tuition Fee (default: 6000000): ", 6000000);
        // Controller tự phân tích số điện thoại để giảm giá học phí
        if (phone.matches(Acceptable.VIETTEL_VALID) || phone.matches(Acceptable.VNPT_VALID)) {
            tuitionFee = tuitionFee * 0.65; 
            menu.showMessage("Applied 35% discount.");
        }

        // chuyển dữ lieu thành cục student
        Student newStu = new Student(id, name, phone, email, mCode, tuitionFee);
        
        // dem xuống thêm vào BO. Nhận true thì báo thành công.
        if (students.add(newStu)) {
            menu.showMessage("Registration successful!");
        } else {
            menu.showMessage("Registration failed!");
        }
    }

    // LUỒNG: UPDATE (Luồng này y hệt ADD, chỉ khác là gọi BO hàm update)
    private void updateRegistration() {
        menu.showMessage("--- Update Registration ---");
        String id = inputter.getString("Enter Student ID to update: ", null);
        
        if (students.searchById(id) == null) {
            menu.showMessage("Student ID not found!");
            return;
        }

        String name = inputter.getString("Enter new Name: ", Acceptable.NAME_VALID);
        String phone = inputter.getString("Enter new Phone: ", Acceptable.PHONE_VALID);
        String email = inputter.getString("Enter new Email: ", Acceptable.EMAIL_VALID);
        
        mountains.displayList();
        String mCode;
        while (true) {
            mCode = inputter.getString("Enter new Mountain Code: ", null);
            if (mountains.searchById(mCode) != null) break;
            menu.showMessage("Mountain code not found!");
        }

        double tuitionFee = inputter.getDouble("Enter new Tuition Fee: ");
        if (phone.matches(Acceptable.VIETTEL_VALID) || phone.matches(Acceptable.VNPT_VALID)) {
            tuitionFee = tuitionFee * 0.65;
        }

        // Gọi hàm Update của BO
        if (students.update(id, name, phone, email, mCode, tuitionFee)) {
            menu.showMessage("Update successfully!");
        } else {
            menu.showMessage("Update failed!");
        }
    }

    // LUỒNG: XÓA
    private void deleteRegistration() {
        menu.showMessage("--- Delete Registration ---");
        String id = inputter.getString("Enter Student ID to delete: ", null); // Không cần ép Regex chỗ này cũng được
        
        // Kiểm tra xem nó có tồn tại không mới xóa
        if (students.searchById(id) == null) {
            menu.showMessage("This student has not registered yet!");
            return;
        }

        // Xác nhận lần cuối
        String confirm = inputter.getString("Are you sure you want to delete? (Y/N): ", null);
        if (confirm.equalsIgnoreCase("Y")) {
            if (students.delete(id)) { // Đẩy lệnh Delete xuống BO
                menu.showMessage("Delete successfully!");
            } else {
                menu.showMessage("Delete failed!");
            }
        }
    }

    // LUỒNG: SEARCH
    private void searchRegistration() {
        menu.showMessage("--- Search Registration ---");
        String id = inputter.getString("Enter Student ID to search: ", null);
        Student s = students.searchById(id); // Ðem ID xuống BO nhờ tìm
        
        if (s != null) {
            // Tự thân Controller dùng View để trang trí in kết quả
            System.out.println("----------------------------------------------------------------------------------");
            System.out.println(s.toString());
            System.out.println("----------------------------------------------------------------------------------");
        } else {
            menu.showMessage("No one matches the search criteria!");
        }
    }

    // LUỒNG: FILTER (Lọc danh sách theo cơ sở)
    private void filterData() {
        menu.showMessage("--- Filter Data by Campus ---");
        String campus = inputter.getString("Enter Campus code (Ex: SE, HE): ", null).toUpperCase();
        
        boolean found = false;
        // Controller mượn cái list từ BO lên để tự duyệt
        for (Student s : students.getList()) {
            if (s.getId().toUpperCase().startsWith(campus)) { // Kiểm tra ID có bắt đầu bằng SE, HE...
                System.out.println(s);
                found = true;
            }
        }
        if (!found) {
            menu.showMessage("No students found for this campus.");
        }
    }

    // LUỒNG: THỐNG KÊ
    private void displayStatistics() {
        // Xin BO Map chứa số liệu đã tính toán (mã núi, số người, tổng tiền)
        Map<String, double[]> stats = students.getStatistics();
        if (stats.isEmpty()) {
            menu.showMessage("No data to display.");
            return;
        }
        
        System.out.println("-----------------------------------------------------------------");
        System.out.println("Peak Name            | Number of Participants | Total Cost");
        System.out.println("-----------------------------------------------------------------");
        
        // Bóc từng dòng dữ liệu trong Map ra in
        for (Map.Entry<String, double[]> entry : stats.entrySet()) {
            String mCode = entry.getKey();
            double[] data = entry.getValue();
            
            // Dem BO Mountains ra nhờ tra tên núi từ cái mã mCode
            Mountain m = mountains.searchById(mCode);
            String mName = (m != null) ? m.getName() : mCode; // Đề phòng tìm k ra núi
           
            System.out.printf("%-20s | %-22d | %.0f VNĐ\n", mName, (int)data[0], data[1]);
        }
        System.out.println("-----------------------------------------------------------------");
    }

    private void checkAndExit() {
        // Hỏi BO xem còn chưa Save ổ cứng không
        if (!students.isSaved()) { 
            String ans = inputter.getString("You have unsaved changes. Save before exit? (Y/N): ", null);
            if (ans.equalsIgnoreCase("Y")) {
                students.saveToFile();
                menu.showMessage("Data saved.");
            }
        }
        menu.showMessage("Goodbye!");
    }
    
}

