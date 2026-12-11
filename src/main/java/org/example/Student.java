package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;

/**
 * Class of the students
 * @author Angel Santiago Pita Munevar (2629291)
 */
@EqualsAndHashCode
@Getter
public class Student {
    @Setter
    private String studentId;
    private String studentName;
    @Setter
    private Gender gender;
    @Setter
    private Address address;
    @Setter
    private Department department;
    private ArrayList<Course> registeredCourses;

    private static int nextId = 1;

    public enum Gender {
        MALE, FEMALE
    }

    public Student(String studentName, Gender gender, Department department, Address address) {
        this.studentId = String.format("S%06d", nextId++);
        this.studentName = Util.toTitleCase(studentName);
        this.gender = gender;
        this.department = department;
        this.address = address;
        this.registeredCourses = new ArrayList<>();
    }

    /**
     * Checks if the student is already in the course, if not the student is added to the course
     * @param course course to add the student
     * @return false if the student is already in the course, true if the student is not in the course
     */
    public boolean registerCourse(Course course) {
        if (course == null || registeredCourses.contains(course)) {
            return false;
        }

        registeredCourses.add(course);
        course.getRegisteredStudents().add(this);

        for (Assignment assignment : course.getAssignments()) {
            assignment.getScores().add(null);
        }

        course.getFinalScores().add(null);

        return true;
    }

    /**
     * Checks if the student is in the course, if true the student is removed from the course
     * @param course course to remove the student
     * @return false if the student is not in the course, true if the student was in the course
     */
    public boolean dropCourse(Course course) {
        if (course == null || !registeredCourses.contains(course)) {
            return false;
        }

        registeredCourses.remove(course);
        course.getRegisteredStudents().remove(this);

        return true;
    }

    public String toSimplifiedString() {
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", departmentName=" + department.getDepartmentName() +
                '}';
    }

    @Override
    public String toString() {
        String message = "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", gender=" + gender +
                ", address=" + address +
                ", department=" + department +
                ", registeredCourses=[";

        for (Course registeredcourse : registeredCourses) {
            message += registeredcourse.toSimplifiedString() + ", ";
        }

        message += "]}";

        return message;
    }

    public void setStudentName(String studentName) {
        this.studentName = Util.toTitleCase(studentName);
    }
}
