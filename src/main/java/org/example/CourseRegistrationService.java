package org.example;

import java.util.ArrayList;

public class CourseRegistrationService {

    // ArrayList of courses
    private ArrayList<Course> courseList = new ArrayList<>();

    // Save Course
    public void saveCourse(Course course) {

        courseList.add(course);

        System.out.println("Course saved successfully.");
    }

    // Display All Courses
    public void displayAllCourses() {

        if (courseList.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }

        System.out.println("\nCourse List:");

        for (Course c : courseList) {

            System.out.println(
                    "Course ID: " + c.getCourseID() +
                            " | Course Name: " + c.getCourseName() +
                            " | Program: " + c.getProgram()
            );
        }
    }

    // Update Course
    public void updateCourse(String courseID, String newName, String newProgram) {

        for (Course c : courseList) {

            if (c.getCourseID().equals(courseID)) {

                c.setCourseName(newName);
                c.setProgram(newProgram);

                System.out.println("Course updated successfully.");
                return;
            }
        }

        System.out.println("Course not found.");
    }

    // Remove Course
    public void removeCourse(String courseID) {

        for (Course c : courseList) {

            if (c.getCourseID().equals(courseID)) {

                courseList.remove(c);

                System.out.println("Course removed successfully.");
                return;
            }
        }

        System.out.println("Course not found.");
    }
}