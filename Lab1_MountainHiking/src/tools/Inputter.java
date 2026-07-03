/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tools;
import java.util.Scanner;

// Lớp này đóng vai trò nhận dữ lieu nhập từ người dùng.
public class Inputter {
    private Scanner sc = new Scanner(System.in);

    // Hàm ép nhập chuỗi đúng Regex
    public String getString(String msg, String regex) {
        while (true) {
            System.out.print(msg); 
            String input = sc.nextLine().trim();
            
            if (input.isEmpty()) {
                System.out.println("Input cannot be empty!");
                continue; // Bắt nhập lại
            }
            // Nếu có truyền Regex vào VÀ dữ liệu gõ không khớp Regex -> Bắt nhập lại
            if (regex != null && !input.matches(regex)) {
                System.out.println("Invalid format. Please try again!");
                continue;
            }
            return input; // Dữ liệu ok thì trả về cho Controller
        }
    }

    // Hàm ép nhập số thực (tiền) phải > 0
    public double getDouble(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                double value = Double.parseDouble(sc.nextLine().trim());
                if (value > 0) return value; 
                System.out.println("Value must be > 0!");
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format!");
            }
        }
    }
    
    public double getDoubleWithDefault(String msg, double defaultValue){
      while (true) {
            try {
                System.out.println(msg);;
                String input = sc.nextLine().trim();
                if (input.isEmpty()) {
                    return defaultValue;
                }
                double value = Double.parseDouble(input);
                if (value > 0) return value; 
                System.out.println("Value must be > 0!");
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format!");

            }

        }

    }
    }

                

