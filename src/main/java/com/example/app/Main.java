package com.example.app;

import java.util.List;
import java.util.Scanner;

import com.example.app.dao; 

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n1. Add Student\n2. View Students\n3. Update Student\n4. Delete Student\n5. Exit");
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter age: ");
                    int age = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter course: ");
                    String course = scanner.nextLine();
                    dao.addStudent(name, age, course);
                    break;
                case 2:
                    List<String[]> students = dao.getAllStudents();
                    System.out.println("\nStudents List:");
                    for (String[] student : students) {
                        System.out.println("Name: " + student[0] + ", Age: " + student[1] + ", Course: " + student[2]);
                    }
                    break;
                case 3:
                    System.out.print("Enter Student ID to update: ");
                    int idToUpdate = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter new name: ");
                    String newName = scanner.nextLine();
                    System.out.print("Enter new age: ");
                    int newAge = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter new course: ");
                    String newCourse = scanner.nextLine();
                    dao.updateStudent(idToUpdate, newName, newAge, newCourse);
                    break;
                case 4:
                    System.out.print("Enter Student ID to delete: ");
                    int idToDelete = scanner.nextInt();
                    dao.deleteStudent(idToDelete);
                    break;
                case 5:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
