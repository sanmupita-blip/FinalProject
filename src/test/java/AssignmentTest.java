import org.example.Assignment;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

public class AssignmentTest {
    @Test
    void calcAssignmentAvg_EqualsScores() {
        Integer[] scoresNums = {90, 90, 90, 90};
        ArrayList<Integer> scores = new ArrayList<>(Arrays.asList(scoresNums));

        Assignment input = new Assignment(null, 0, scores);
        double expectedResult = 90;
        double result = input.calcAssignmentAvg();

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void calcAssignmentAvg_MultiplesScores() {
        Integer[] scoresNums = {70, 65, 90, 92};
        ArrayList<Integer> scores = new ArrayList<>(Arrays.asList(scoresNums));

        Assignment input = new Assignment(null, 0, scores);
        double expectedResult = 79.25;
        double result = input.calcAssignmentAvg();

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void calcAssignmentAvg_NullArrayList() {
        ArrayList<Integer> scores = null;

        Assignment input = new Assignment(null, 0, scores);
        double expectedResult = Double.NaN;
        double result = input.calcAssignmentAvg();

        Assertions.assertEquals(expectedResult, result);
    }

    @Test
    void calcAssignmentAvg_EmptyArrayList() {
        ArrayList<Integer> scores = new ArrayList<>();

        Assignment input = new Assignment(null, 0, scores);
        double expectedResult = Double.NaN;
        double result = input.calcAssignmentAvg();

        Assertions.assertEquals(expectedResult, result);
    }
}

