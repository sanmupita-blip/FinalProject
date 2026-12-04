import org.example.Address;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AddressTest {
    @Test
    void isisPostalCodeValid_ValidCode() {
        String input = "A1B2C3";
        boolean expectedResult = true;
        boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void isisPostalCodeValid_NullCode() {
        String input = null;
        boolean expectedResult = false;
        boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void isisPostalCodeValid_AllNumbers() {
        String input = "123456";
        boolean expectedResult = false;
        boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void isisPostalCodeValid_AllLetters() {
        String input = "ABCDEF";
        boolean expectedResult = false;
        boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void isisPostalCodeValid_SpecialChar() {
        String input = "@#$%&*";
        boolean expectedResult = false;
        boolean result = Address.isPostalCodeValid(input);

        Assertions.assertEquals(expectedResult, result);
    }
}
