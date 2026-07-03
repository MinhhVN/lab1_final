/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;
import java.util.Scanner;
/**
 *
 * @author tonyn
 */
// Tầng này chứa các lệnh System.out.println
public class Menu {
    private Scanner sc = new Scanner(System.in);

   public void showMenu() {
        System.out.println("=========================================");
        System.out.println("1. New Registration");
        System.out.println("2. Update Registration Information");
        System.out.println("3. Display Registered List");
        System.out.println("4. Delete Registration Information");
        System.out.println("5. Search Registration Information");
        System.out.println("6. Filter Data By Campus");
        System.out.println("7. Statistics of Registration Numbers by Location:");
        System.out.println("8. Save to File");
        System.out.println("9. Exit ");
        System.out.println("=========================================");
    }

    public int getChoice() {
        System.out.print("Enter your choice: ");
        try {
            return Integer.parseInt(sc.nextLine());
        } catch (Exception e) {
            return -1;
        }
    }

    public void showMessage(String msg) {
        System.out.println(">>> " + msg);
    }
}
