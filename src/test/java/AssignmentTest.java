import org.example.Assignment;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AssignmentTest {
    @Test
    void calcAssignmentAvg_normalScores() {
        Assignment assignment = new Assignment(null, 0);
        assignment.getScores().add(80);
        assignment.getScores().add(90);

        double expectedResult = 85.0;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expectedResult, result, 0.001);
    }

    @Test
    void calcAssignmentAvg_nullArray() {
        Assignment assignment = new Assignment(null, 0);
        assignment.setScores(null);

        double expectedResult = Double.NaN;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expectedResult, result, 0.001);
    }

    @Test
    void calcAssignmentAvg_EmptyArray() {
        Assignment assignment = new Assignment(null, 0);

        double expectedResult = Double.NaN;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expectedResult, result, 0.001);
    }

    @Test
    void calcAssignmentAvg_ZeroScores() {
        Assignment assignment = new Assignment(null, 0);
        assignment.getScores().add(0);
        assignment.getScores().add(0);

        double expectedResult = 0.0;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expectedResult, result, 0.001);
    }
}
