import org.example.Department;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class DepartmentTest {
    @Test
    void isDepartmentNameValid_ValidName() {
        String input = "Science";
        boolean expectedResult = true;
        boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void isDepartmentNameValid_NameSpaceMiddle() {
        String input = "Computer Science";
        boolean expectedResult = true;
        boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void isDepartmentNameValid_NullString() {
        String input = null;
        boolean expectedResult = false;
        boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void isDepartmentNameValid_CharsAndDigits() {
        String input = "CS101";
        boolean expectedResult = false;
        boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void isDepartmentNameValid_SpecialChars() {
        String input = "@#$%^";
        boolean expectedResult = false;
        boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void isDepartmentNameValid_SpecialCharsWithSpace() {
        String input = "!@#$ %^&";
        boolean expectedResult = false;
        boolean result = Department.isDepartmentNameValid(input);

        Assertions.assertEquals(expectedResult, result);
    }
}
