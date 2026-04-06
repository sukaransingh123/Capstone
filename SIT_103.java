// Employee management system - Diamond Problem Resolution
// Classic structure: Employee -> EmailNotification & SMSNotification

import java.util.Scanner;

interface Employee {
    void notifyEmployee();
}

interface EmailNotification {
    default void notifyEmployee() {
        System.out.println("Employee notified via Email");
    }
}

interface SMSNotification {
    default void notifyEmployee() {
        System.out.println("Employee notified via SMS");
    }
}

class EmployeeNotifier implements Employee, EmailNotification, SMSNotification {
    private Scanner sc = new Scanner(System.in);
    
    @Override
    public void notifyEmployee() {
        System.out.println("Choose notification mode:");
        System.out.println("1: Email");
        System.out.println("2: SMS");
        System.out.print("Choice: ");
        
        int choice = sc.nextInt();
        
        if (choice == 1) {
            EmailNotification.super.notifyEmployee();
        } else if (choice == 2) {
            SMSNotification.super.notifyEmployee();
        } else {
            System.err.println("Invalid choice");
        }
    }
}

public class SIT_103 {
    public static void main(String[] args) {
        EmployeeNotifier notifier = new EmployeeNotifier();
        
        // Demo multiple notifications
        for (int i = 0; i < 2; i++) {
            notifier.notifyEmployee();
        }
        // sc.close(); // Avoid in loop, but good practice
    }
}

