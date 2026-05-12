package org.example;

import java.util.ArrayList;

public class StudentRegistrationService {

    // ArrayList of students
    private ArrayList<Student> studentList = new ArrayList<>();

    // Save Student
    public void saveStudent(Student student) {
        studentList.add(student);
        System.out.println("Student saved successfully.");
    }

    // Display All Students
    public void displayAllStudents() {

        if (studentList.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.println("\nStudent List:");

        for (Student s : studentList) {
            System.out.println(
                    "Student ID: " + s.getStudentID() +
                            " | Name: " + s.getStudentName() +
                            " | Program: " + s.getProgram()
            );
        }
    }

    // Update Student
    public void updateStudent(String studentID, String newName, String newProgram) {

        for (Student s : studentList) {

            if (s.getStudentID().equals(studentID)) {

                s.setStudentName(newName);
                s.setProgram(newProgram);

                System.out.println("Student updated successfully.");
                return;
            }
        }

        System.out.println("Student not found.");
    }

    // Remove Student
    public void removeStudent(String studentID) {

        for (Student s : studentList) {

            if (s.getStudentID().equals(studentID)) {

                studentList.remove(s);

                System.out.println("Student removed successfully.");
                return;
            }
        }

        System.out.println("Student not found.");
    }
}