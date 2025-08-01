package com.example.app;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class dao {


    public static void addStudent(String name, int age, String course) {
        try (Connection conn = dbconnection.getConnection()) {
            PreparedStatement ps = conn.prepareStatement("INSERT INTO studentsA (name, age, course) VALUES (?, ?, ?)");
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, course);
            ps.executeUpdate();
            System.out.println("Student added successfully.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public static List<String[]> getAllStudents() {
        List<String[]> students = new ArrayList<>();
        try (Connection conn = dbconnection.getConnection()) {
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM studentsA");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                students.add(new String[] { rs.getString("name"), String.valueOf(rs.getInt("age")),
                        rs.getString("course") });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return students;
    }

  
    public static void updateStudent(int id, String name, int age, String course) {
        try (Connection conn = dbconnection.getConnection()) {
            PreparedStatement ps = conn.prepareStatement("UPDATE studentsA SET name=?, age=?, course=? WHERE id=?");
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, course);
            ps.setInt(4, id);
            int rowsUpdated = ps.executeUpdate();
            if (rowsUpdated > 0) {
                System.out.println("Student updated successfully.");
            } else {
                System.out.println("No student found with the given ID.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public static void deleteStudent(int id) {
        try (Connection conn = dbconnection.getConnection()) {
            PreparedStatement ps = conn.prepareStatement("DELETE FROM studentsA WHERE id=?");
            ps.setInt(1, id);
            int rowsDeleted = ps.executeUpdate();
            if (rowsDeleted > 0) {
                System.out.println("Student deleted successfully.");
            } else {
                System.out.println("No student found with the given ID.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
