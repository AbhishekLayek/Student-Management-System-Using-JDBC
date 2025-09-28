package com.jsp.controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import com.jsp.model.Student;

public class StudentController {
	static Scanner sc = new Scanner(System.in);
	
	public void saveStudent(Student student) {
		try {
			Class.forName("org.postgresql.Driver");
			
			Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/student", "postgres", "root");
			
			PreparedStatement pstmt = con.prepareStatement("insert into student values(?,?,?,?,?,?,?,?,?)");
			
			pstmt.setInt(1, student.getId());
			
			pstmt.setString(2, student.getName());
			
			pstmt.setString(3, student.getEmail());
			
			pstmt.setString(4, student.getPassword());
		
			pstmt.setString(5, student.getDob());
			
			pstmt.setString(6, student.getGender());
			
			pstmt.setString(7, student.getAddress());
			
			pstmt.setLong(8, student.getMob());
			
			pstmt.setString(9, student.getRelationShipStatus());
			
			int n = pstmt.executeUpdate();
			
			System.out.println(n + " Student Are Saved\n");
			
			con.close();
		}
		catch(ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
	
	// Find Student By Id
	
	public void findStudentById(int stuId) {
		try {
			Class.forName("org.postgresql.Driver");
			
			Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/student", "postgres", "root");
			
			PreparedStatement pstmt = con.prepareStatement("select * from student where id = ?");
			
			pstmt.setInt(1, stuId);
			
			ResultSet rs = pstmt.executeQuery();
			
			boolean b = rs.next();
			
			if(!b) {
				System.out.println("\nRecord Not Found\n");
			}
			
			else {
				System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getString(3) + " " + rs.getString(4) + " " + rs.getString(5) + " " + rs.getString(6) + " " + rs.getString(7) + " " + rs.getLong(8) + " " + rs.getString(9));
			}
			
			con.close();
		}
		catch(ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
	
	// Update Student By Id
	
	public void updateStudentById(int stuId, String newRelationShipStatus) {
		try {
			Class.forName("org.postgresql.Driver");
			
			Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/student", "postgres", "root");
			
			PreparedStatement pstmt = con.prepareStatement("update student set relationship = ? where id = ?");
			
			pstmt.setString(1, newRelationShipStatus);
			pstmt.setInt(2, stuId);
			
			int n = pstmt.executeUpdate();
			
			if(n != 0) {
				System.out.println(n + " Records Are Updated\n");
			}
			else {
				System.out.println("\nRecord Not Found\n");
			}
			
			con.close();
		}
		catch(ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
	
	// Delete Student By Id
	
	public void deleteStudentById(int stuId) {
		try {
			Class.forName("org.postgresql.Driver");
			
			Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/student", "postgres", "root");
			
			PreparedStatement pstmt = con.prepareStatement("delete from student where id = ?");
			
			pstmt.setInt(1, stuId);
			
			int n = pstmt.executeUpdate();
			
			if(n != 0) {
				System.out.println(n + " Records Are Deleted\n");
			}
			else {
				System.out.println("\nRecord Not Found\n");
			}
		}
		catch(ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
	
	// Find All Student
	
	public void findAllStudent() {
		try {
			Class.forName("org.postgresql.Driver");
			
			Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/student", "postgres", "root");
			
			PreparedStatement pstmt = con.prepareStatement("select * from student");
			
			ResultSet rs = pstmt.executeQuery();
			
			boolean b = rs.next();
			
			if(!b) {
				System.out.println("\nRecord Not Found\n");
			}
			else {
				do {
					System.out.println("\n" + rs.getInt(1) + " " + rs.getString(2) + " " + rs.getString(3) + " " + rs.getString(4) + " " + rs.getString(5) + " " + rs.getString(6) + " " + rs.getString(7) + " " + rs.getLong(8) + " " + rs.getString(9) + "\n");
				}
				while(rs.next());
			}
			
			con.close();
		}
		catch(ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
}
