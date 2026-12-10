import org.example.Address;
import org.example.Course;
import org.example.Department;
import org.example.Student;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StudentTest {
    @Test
    void registerCourse_ValidCourse() {
        Department department = new Department("Science");
        Address address = new Address(12345, "LaFayette", "Canada", Address.Province.QC, "1A2B3C");
        Course course = new Course("Programming", 0, department);
        Student student = new Student("Kevin", Student.Gender.MALE, department, address);

        boolean result = student.registerCourse(course);

        Assertions.assertTrue(result);
        Assertions.assertTrue(student.getRegisteredCourses().contains(course));
        Assertions.assertTrue(course.getRegisteredStudents().contains(student));
    }

    @Test
    void registerCourse_AddSameCourse() {
        Department department = new Department("Science");
        Address address = new Address(12345, "LaFayette", "Canada", Address.Province.QC, "1A2B3C");
        Course course = new Course("Programming", 0, department);
        Student student = new Student("Kevin", Student.Gender.MALE, department, address);
        student.registerCourse(course);

        boolean result = student.registerCourse(course);
        boolean expectedResult = false;

        Assertions.assertEquals(expectedResult, result);
        Assertions.assertEquals(1, student.getRegisteredCourses().size());
    }

    @Test
    void registerCourse_NullCourse() {
        Department department = new Department("Science");
        Address address = new Address(12345, "LaFayette", "Canada", Address.Province.QC, "1A2B3C");
        Course course = null;
        Student student = new Student("Kevin", Student.Gender.MALE, department, address);

        boolean result = student.registerCourse(course);
        boolean expectedResult = false;

        Assertions.assertEquals(expectedResult, result);
        Assertions.assertEquals(0, student.getRegisteredCourses().size());
    }

    @Test
    void dropCourse_ValidCourse() {
        Department department = new Department("Science");
        Address address = new Address(12345, "LaFayette", "Canada", Address.Province.QC, "1A2B3C");
        Course course = new Course("Programming", 0, department);
        Student student = new Student("Kevin", Student.Gender.MALE, department, address);
        student.registerCourse(course);

        boolean result = student.dropCourse(course);

        Assertions.assertTrue(result);
        Assertions.assertFalse(student.getRegisteredCourses().contains(course));
        Assertions.assertFalse(course.getRegisteredStudents().contains(student));
    }

    @Test
    void dropCourse_NonexistentCourse() {
        Department department = new Department("Science");
        Address address = new Address(12345, "LaFayette", "Canada", Address.Province.QC, "1A2B3C");
        Course course = new Course("Programming", 0, department);
        Student student = new Student("Kevin", Student.Gender.MALE, department, address);

        boolean result = student.dropCourse(course);
        boolean expectedResult = false;

        Assertions.assertEquals(expectedResult, result);
        Assertions.assertEquals(0, student.getRegisteredCourses().size());
    }

    @Test
    void dropCourse_NullCourse() {
        Department department = new Department("Science");
        Address address = new Address(12345, "LaFayette", "Canada", Address.Province.QC, "1A2B3C");
        Course course = null;
        Student student = new Student("Kevin", Student.Gender.MALE, department, address);

        boolean result = student.dropCourse(course);
        boolean expectedResult = false;

        Assertions.assertEquals(expectedResult, result);
        Assertions.assertEquals(0, student.getRegisteredCourses().size());
    }
}

/*
list of method to create a unit
 public boolean registerCourse(Course course)
 public boolean dropCourse(Course course)
 */