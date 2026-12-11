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
@EqualsAndHashCode
public class Course {
    @Setter
    private String courseId;
    private String courseName;
    @Setter
    private double credits;
    @Setter
    private Department department;
    @Setter
    private ArrayList<Assignment> assignments;
    @Setter
    private ArrayList<Student> registeredStudents;
    @Setter
    private ArrayList<Integer> finalScores;

    private static int nextId = 1;

    public Course(String courseName, double credits, Department department) {
        this.courseId = String.format("C-%s-%02d", department.getDepartmentId(), nextId++);
        this.courseName = Util.toTitleCase(courseName);
        this.credits = credits;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
        this.finalScores = new ArrayList<>();
    }

    /**
     * Checks if the sum of weights of all assignments of that course are equals to 100
     * @return true if the sum of weighs is 100;
     */
    public boolean isAssignmentWeightValid() {
        double sum = 0;

        for (Assignment assigment : assignments) {
            sum += assigment.getWeight();
        }

        return Math.round(sum - 100.0) < 0.000001;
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
        student.getRegisteredCourses().add(this);

        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }

        finalScores.add(null);

        return true;
    }

    /**
     * Calculates the weighted average score of a student
     * @return the weighted average score of a student
     */
    public int[] calcStudentsAverage() {
        int[] averages = new int[registeredStudents.size()];

        for (int i = 0; i < registeredStudents.size(); i++) {
            double avg = 0;

            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);

                if (score != null) {
                    avg += score * (assignment.getWeight() / 100.0);
                }
            }

            averages[i] = (int) Math.round(avg);
        }

        return averages;
    }

    /**
     * Adds a new assignment to the course
     * @param assignmentName the name of the assignment added
     * @param weight the weight of the assignment added
     * @return always true
     */
    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(assignmentName, weight);

        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
        }

        assignments.add(assignment);

        return true;
    }

    /**
     * Generates random scores for each assignment and calculates tge final score for each student
     */
    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }

        int[] averages = calcStudentsAverage();

        finalScores.clear();

        for (int average : averages) {
            finalScores.add(average);
        }
    }

    /**
     * Displays the scores of a course in a table, with the assignment averages and student weighted average
     */
    public void displayScores() {
        System.out.printf("Course: %s (%s)", courseName, courseId);

        System.out.printf("%8s%-16s", "", "");

        for (Assignment assignment : assignments) {
            System.out.printf("%15s", assignment.getAssignmentName());
        }

        System.out.printf("%15s%n", "Final Score");

        for (int i = 0; i < registeredStudents.size(); i++) {
            System.out.printf("%8s%-16s", "", registeredStudents.get(i).getStudentName());

            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);
                System.out.printf("%15s", (score == null) ? "-" : score);

            }

            Integer finalScore = finalScores.get(i);
            System.out.printf("%15s%n", finalScore == null ? "-" : finalScore);
        }

        System.out.printf("%8s%-16s", "", "Average");
        for (Assignment assignment : assignments) {
            System.out.printf("%15d", Math.round(assignment.calcAssignmentAvg()));
        }
        System.out.println();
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

    public void setCourseName(String courseName) {
        this.courseName = Util.toTitleCase(courseName);
    }
}
