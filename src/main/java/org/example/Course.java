package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;

/**
 * Class of courses
 * @author Angel Santiago Pita Munevar(2629291)
 */
@Getter
@Setter
@EqualsAndHashCode
public class Course {
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private ArrayList<Assignment> assignments;
    private ArrayList<Student> registeredStudents;

    private static int nextId = 1;

    /**
     * Checks if the sum of weights of all assignments of that course are equals to 100
     * @return true if the sum of weighs is 100;
     */
    public boolean isAssignmentWeightValid() {
        double sum = 0;

        for (Assignment assigment : assignments) {
            sum += assigment.getWeight();
        }

        return sum == 100;
    }

    /**
     * Checks if the student is already in the register student, if not add the student
     * @param student the student to be added
     * @return true, if the student was not already in the register student of the course
     */
    public boolean registerStudent(Student student) {
        if (student == null || registeredStudents.contains(student)) {
            return false;
        }

        registeredStudents.add(student);
        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }

        return true;
    }

    /**
     * Calculates the weighted average score of a student
     * @return the weighted average score of a student
     */
    public int[] calcStudentsAverage() {
        int[] averages = new int[registeredStudents.size()];

        for (int i = 0; i < registeredStudents.size(); i++) {
            double total = 0;

            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);
                if (score != null) {
                    total += score * (assignment.getWeight() / 100.0);
                }
            }

            averages[i] = (int) Math.round(total);
        }

        return averages;
    }

    public String toSimplifiedString() {
        return "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", credits=" + credits +
                ", departmentName=" + department.getDepartmentName()+
                '}';
    }

    @Override
    public String toString() {
        String message = "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", departmentName=" + department.getDepartmentName() +
                ", assignments=" + assignments +
                ", assignmentsWeightValid=" + isAssignmentWeightValid() +
                ", registeredStudents=[";

        for (Student registeredStudent : registeredStudents) {
            message += registeredStudent.toSimplifiedString() + ", ";
        }

        message += "]}";

        return message;
    }
}
