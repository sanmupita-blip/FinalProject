import org.example.Util;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class UtilTest {
    @Test
    void toTitleCase_LowerCase() {
        String str = "angel santiago";
        String expectedResult = "Angel Santiago";
        String result = Util.toTitleCase(str);

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void toTitleCase_UpperCase() {
        String str = "ANGEL SANTIAGO";
        String expectedResult = "Angel Santiago";
        String result = Util.toTitleCase(str);

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void toTitleCase_MixedCase() {
        String str = "AnGeL sAnTiAgO";
        String expectedResult = "Angel Santiago";
        String result = Util.toTitleCase(str);

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void toTitleCase_SpecialChar() {
        String str = "#$%^ @!%^";
        String expectedResult = "#$%^ @!%^";
        String result = Util.toTitleCase(str);

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void toTitleCase_EmptyString() {
        String str = "";
        String expectedResult = "";
        String result = Util.toTitleCase(str);

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void toTitleCase_Null() {
        String str = null;
        String expectedResult = null;
        String result = Util.toTitleCase(str);

        Assertions.assertEquals(expectedResult, result);
    }
}
