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
}

/*
int[] calcStudentsAverage()
boolean addAssignment(String assignmentName, double weight)
 */
