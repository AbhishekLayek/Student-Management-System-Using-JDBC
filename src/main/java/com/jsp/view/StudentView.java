package com.jsp.view;

import java.util.Scanner;

import com.jsp.controller.StudentController;
import com.jsp.model.Student;

public class StudentView {
	static Scanner sc = new Scanner(System.in);
	
	private static Student	getStudentObject() {
	
		System.out.println("Enter Student Id:");
		int id = sc.nextInt();
		System.out.println("Enter Student Name:");
		sc.nextLine(); // Dummy Statement
		String name = sc.nextLine();
		System.out.println("Enter Student Email:");
		String email = sc.nextLine();
		System.out.println("Enter Student Password:");
		String password = sc.nextLine();
		System.out.println("Enter Student Date Of Birth:");
		String dob = sc.nextLine();
		System.out.println("Enter Student Gender:");
		String gender = sc.nextLine();
		System.out.println("Enter Student Address:");
		String address = sc.nextLine();
		System.out.println("Enter Student Mobile Number:");
		long mob = sc.nextLong();
		System.out.println("Enter Student RelationShip Status:");
		sc.nextLine(); // Dummy Statement
		String relationShipStatus = sc.nextLine();
		
		Student s = new Student();
		s.setId(id);
		s.setName(name);
		s.setEmail(email);
		s.setPassword(password);
		s.setDob(dob);
		s.setGender(gender);
		s.setAddress(address);
		s.setMob(mob);
		s.setRelationShipStatus(relationShipStatus);
		
		return s;
	}
	
	public static void main(String[] args) {
		
		System.out.println("WELCOME TO STUDENT MANAGEMENT SYSTEM\n\n");
		StudentController controller = new StudentController();
		
		while(true) {
			System.out.println("OPTIONS:\n");
			System.out.println("1. Save Student");
			System.out.println("2. Find Student By Id");
			System.out.println("3. Update Student By Id");
			System.out.println("4. Delete Student By Id");
			System.out.println("5. Find All");
			System.out.println("6. Exit\n");
			
			System.out.println("Enter Your Choice: ");
			int choice = sc.nextInt();
			
			switch(choice){
				
				case 1:  // Create Student And Save
				{
					Student s = getStudentObject();
					controller.saveStudent(s);
					break;
				}
					
				case 2:
				{
					System.out.println("Enter Student Id Which You Want To Find:");
					int stuId = sc.nextInt();
					controller.findStudentById(stuId);
					break;
				}
					
				case 3:
				{
					System.out.println("Enter Student Id Which You Want To Update:");
					int stuId = sc.nextInt();
					System.out.println("Enter New Relationship Status:");
					sc.nextLine();
					String newRelationShipStatus = sc.nextLine();
					controller.updateStudentById(stuId, newRelationShipStatus);
					break;
				}
					
				case 4:
				{
					System.out.println("Enter Student Id Which You Want To Delete");
					int stuId = sc.nextInt();
					controller.deleteStudentById(stuId);
					break;
				}
					
				case 5:
				{
					controller.findAllStudent();
					break;
				}
					
				case 6:
				{
					System.out.println("\nThank You");
					return;
	
				}
			
				default:
				{
					System.out.println("Invalid Choice");
					break;
				}
				
			}
				
		}
		
	}
}
