/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;
import java.io.Serializable;
// Class này đại diện cho mountain, chỉ chứa các biến và hàm getter.
// Tầng này KHÔNG chứa logic tính toán hay in ra màn hình.
public class Student implements Serializable {
    private String id;
    private String name;
    private String phone;
    private String email;
    private String mountainCode;
    private double tuitionFee; 

    // Hàm khởi tạo nhét dữ liệu vào
    public Student(String id, String name, String phone, String email, String mountainCode, double tuitionFee) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.mountainCode = mountainCode;
        this.tuitionFee = tuitionFee;
    }

    // Getter lấy dữ liệu
    public String getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public String getMountainCode() { return mountainCode; }
    public double getTuitionFee() { return tuitionFee; }

    // Format chuỗi để hiển thị thông tin sinh viên
    @Override
    public String toString() {
        return String.format("%-10s | %-20s | %-12s | %-20s | %-10s | %.0f VNĐ", 
                id, name, phone, email, mountainCode, tuitionFee);
    }
}