import org.example.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CourseTest {
    @Test
    void isAssignmentWeightValid_ValidWeight() {
        Assignment assignment1 = new Assignment("Assignment", 50);
        Assignment assignment2 = new Assignment("Assignment", 50);
        Department department = new Department("Science");
        Course course = new Course("Programming", 0, department);

        course.getAssignments().add(assignment1);
        course.getAssignments().add(assignment2);

        boolean result = course.isAssignmentWeightValid();
        Assertions.assertTrue(result);
    }

    @Test
    void isAssignmentWeightValid_More100Weight() {
        Assignment assignment1 = new Assignment("Assignment", 60);
        Assignment assignment2 = new Assignment("Assignment", 50);
        Department department = new Department("Science");
        Course course = new Course("Programming", 0, department);

        course.getAssignments().add(assignment1);
        course.getAssignments().add(assignment2);

        boolean result = course.isAssignmentWeightValid();
        Assertions.assertFalse(result);
    }

    @Test
    void isAssignmentWeightValid_Below100Weight() {
        Assignment assignment1 = new Assignment("Assignment", 40);
        Assignment assignment2 = new Assignment("Assignment", 50);
        Department department = new Department("Science");
        Course course = new Course("Programming", 0, department);

        course.getAssignments().add(assignment1);
        course.getAssignments().add(assignment2);

        boolean result = course.isAssignmentWeightValid();
        Assertions.assertFalse(result);
    }

    @Test
    void isAssignmentWeightValid_EmptyAssigment() {
        Department department = new Department("Science");
        Course course = new Course("Programming", 0, department);

        boolean result = course.isAssignmentWeightValid();
        Assertions.assertFalse(result);
    }

    @Test
    void registerStudent_ValidStudent() {
        Department department = new Department("Science");
        Address address = new Address(12345, "LaFayette", "Canada", Address.Province.QC, "1A2B3C");
        Course course = new Course("Programming", 0, department);
        Student student = new Student("Fernando", Student.Gender.MALE, department, address);

        boolean result = course.registerStudent(student);

        Assertions.assertTrue(result);
        Assertions.assertTrue(course.getRegisteredStudents().contains(student));
        Assertions.assertTrue(student.getRegisteredCourses().contains(course));
    }

    @Test
    void registerStudent_AddSameStudent() {
        Department department = new Department("Science");
        Address address = new Address(12345, "LaFayette", "Canada", Address.Province.QC, "1A2B3C");
        Course course = new Course("Programming", 0, department);
        Student student = new Student("Fernando", Student.Gender.MALE, department, address);
        course.registerStudent(student);

        boolean result = course.registerStudent(student);
        boolean expectedResult = false;

        Assertions.assertEquals(expectedResult, result);
        Assertions.assertEquals(1, course.getRegisteredStudents().size());
    }

    @Test
    void registerStudent_NullStudent() {
        Department department = new Department("Science");
        Course course = new Course("Programming", 0, department);
        Student student = null;

        boolean result = course.registerStudent(student);
        boolean expectedResult = false;

        Assertions.assertEquals(expectedResult, result);
        Assertions.assertEquals(0, course.getRegisteredStudents().size());
    }

    @Test
    void calcStudentsAverage_NormalCase() {
        Address address = new Address(12, "Saint Michel", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Math");
        Student student = new Student("Fernando", Student.Gender.MALE, department, address);
        Course course = new Course("Linear Algebra", 3, department);
        course.addAssignment("Exam01", 40);
        course.addAssignment("Exam02", 60);
        course.registerStudent(student);

        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(1).getScores().set(0, 90);

        int[] result = new int[]{86};
        int[] expectedResult = course.calcStudentsAverage();

        Assertions.assertArrayEquals(result, expectedResult);
    }

    @Test
    void calcStudentsAverage_NonexistentCourse() {
        Department department = new Department("Math");
        Course course = new Course("Linear Algebra", 3, department);

        int[] result = new int[]{};
        int[] expectedResult = course.calcStudentsAverage();

        Assertions.assertArrayEquals(result, expectedResult);
    }

    @Test
    void calcStudentsAverage_MissingOneScore() {
        Address address = new Address(12, "Saint Michel", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Math");
        Student student = new Student("Fernando", Student.Gender.MALE, department, address);
        Course course = new Course("Linear Algebra", 3, department);
        course.addAssignment("Exam01", 40);
        course.addAssignment("Exam02", 60);

        course.registerStudent(student);
        course.getAssignments().get(0).getScores().set(0, 80);

        int[] result = new int[]{32};
        int[] expectedResult = course.calcStudentsAverage();

        Assertions.assertArrayEquals(result, expectedResult);
    }

    @Test
    void calcStudentsAverage_MultiplesStudent() {
        Address address = new Address(12, "Saint Michel", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Math");
        Student student1 = new Student("Fernando", Student.Gender.MALE, department, address);
        Student student2 = new Student("Andrian", Student.Gender.MALE, department, address);
        Course course = new Course("Linear Algebra", 3, department);
        course.addAssignment("Exam01", 40);
        course.addAssignment("Exam02", 60);

        course.registerStudent(student1);
        course.registerStudent(student2);

        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(1).getScores().set(0, 90);

        course.getAssignments().get(0).getScores().set(1, 70);
        course.getAssignments().get(1).getScores().set(1, 80);

        int[] result = new int[]{86, 76};
        int[] expectedResult = course.calcStudentsAverage();

        Assertions.assertArrayEquals(result, expectedResult);
    }

    @Test
    void addAssignment_ValidAssignment() {
        Department department = new Department("Science");
        Course course = new Course("Introduction To Programming", 3, department);

        String assignmentName = "FinalProject";
        double weight = 40;

        course.addAssignment(assignmentName, weight);

        Assertions.assertEquals(1, course.getAssignments().size());
        Assertions.assertEquals(assignmentName, course.getAssignments().get(0).getAssignmentName());
    }

    @Test
    void addAssignment_MultipleAssignments() {
        Department department = new Department("Science");
        Course course = new Course("Introduction To Programming", 3, department);

        course.addAssignment("Midterm", 40);
        course.addAssignment("FinalProject", 60);

        Assertions.assertEquals(2, course.getAssignments().size());
    }
}
