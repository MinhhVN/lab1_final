/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;
/**
 *
 * @author tonyn
 */
// Class này đại diện cho mountain, chỉ chứa các biến và hàm getter/setter.
// Tầng này KHÔNG chứa logic tính toán hay in ra màn hình.
public class Mountain {
    private String mountainCode; 
    private String name;         
    private String province;     
    private String description;  

    public Mountain(String mountainCode, String name, String province, String description) {
        this.mountainCode = mountainCode;
        this.name = name;
        this.province = province;
        this.description = description;
    }

    // Các hàm getter để lấy thông tin ra ngoài
    public String getMountainCode() { return mountainCode; }
    public String getName() { return name; }
    
    // Hàm toString để format dữ liệu khi cần in ấn
    @Override
    public String toString() {
        return String.format("%-5s | %-20s | %-15s | %s", mountainCode, name, province, description);
    }
}
