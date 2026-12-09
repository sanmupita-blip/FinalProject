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
        
        if (sum != 100.0) {
            return false;
        }

        return true;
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
                ", registeredStudents=[";

        for (Student registeredStudent : registeredStudents) {
            message += registeredStudent.toSimplifiedString() + ", ";
        }

        message += "]}";

        return message;
    }
}
