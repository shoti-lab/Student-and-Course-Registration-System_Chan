package org.example;

import java.util.Scanner;

public class Main {

        public static void main(String[] args) {

                Scanner scanner = new Scanner(System.in);

                // Create services
                StudentRegistrationService studentService = new StudentRegistrationService();
                CourseRegistrationService courseService = new CourseRegistrationService();

                // Sample data (based on your diagram)
                Student s1 = new Student("000123", "John Doe", "Information Technology");
                Student s2 = new Student("000124", "Jane Doe", "Information Technology");

                studentService.saveStudent(s1);
                studentService.saveStudent(s2);

                Course c1 = new Course("00001", "Integrative Programming", "Information Technology");

                courseService.saveCourse(c1);

                int choice;

                do {
                        System.out.println("\n=== STUDENT MENU ===");
                        System.out.println("[1] Save Student");
                        System.out.println("[2] Display Students");
                        System.out.println("[3] Update Student");
                        System.out.println("[4] Remove Student");
                        System.out.println("[5] Display Courses");
                        System.out.println("[0] Exit");

                        System.out.print("Enter choice: ");
                        choice = scanner.nextInt();
                        scanner.nextLine();

                        switch (choice) {

                                case 1:
                                        System.out.print("Enter ID: ");
                                        String id = scanner.nextLine();

                                        System.out.print("Enter Name: ");
                                        String name = scanner.nextLine();

                                        System.out.print("Enter Program: ");
                                        String program = scanner.nextLine();

                                        Student student = new Student(id, name, program);
                                        studentService.saveStudent(student);
                                        break;

                                case 2:
                                        studentService.displayAllStudents();
                                        break;

                                case 3:
                                        System.out.print("Enter ID to update: ");
                                        String updateID = scanner.nextLine();

                                        System.out.print("Enter new Name: ");
                                        String newName = scanner.nextLine();

                                        System.out.print("Enter new Program: ");
                                        String newProgram = scanner.nextLine();

                                        studentService.updateStudent(updateID, newName, newProgram);
                                        break;

                                case 4:
                                        System.out.print("Enter ID to remove: ");
                                        String removeID = scanner.nextLine();

                                        studentService.removeStudent(removeID);
                                        break;

                                case 5:
                                        courseService.displayAllCourses();
                                        break;

                                case 0:
                                        System.out.println("Exiting...");
                                        break;

                                default:
                                        System.out.println("Invalid choice.");
                        }

                } while (choice != 0);

                scanner.close();
        }
}