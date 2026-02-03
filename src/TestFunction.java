import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestFunction {

    @Test
    public void testLetterGradeA() {
        GradeCalculator calc = new GradeCalculator();
        assertEquals("A", calc.getLetterGrade(95));
    }

    @Test
    public void testLetterGradeF() {
        GradeCalculator calc = new GradeCalculator();
        assertEquals("F", calc.getLetterGrade(0));
    }

    @Test
    public void testInvalidInput() {
        GradeCalculator calc = new GradeCalculator();
        assertEquals("Invalid Input", calc.getLetterGrade(-5));
    }

    @Test
    public void testPassingGradeTrue() {
        GradeCalculator calc = new GradeCalculator();
        assertTrue(calc.isPassing(100));
    }

    @Test
    public void testPassingGradeFalse() {
        GradeCalculator calc = new GradeCalculator();
        assertFalse(calc.isPassing(55));
    }

    @Test
    public void testPassingGradeZero() {
        GradeCalculator calc = new GradeCalculator();
        assertFalse(calc.isPassing(0));
    }

    @Test
    public void testCalculateAverageArray() {
        GradeCalculator calc = new GradeCalculator();
        double[] grades = {80, 90, 100};

        double result = calc.calculateAverage(grades);
        assertEquals(90.0, result);
    }

    @Test
    public void testCalculateAverageSingleNumber() {
        GradeCalculator calc = new GradeCalculator();
        double[] grades = {75};

        double result = calc.calculateAverage(grades);
        assertEquals(75.0, result);
    }

    @Test
    public void testCalculateAverageEmptyArray() {
        GradeCalculator calc = new GradeCalculator();
        double[] grades = {};

        double result = calc.calculateAverage(grades);
        assertEquals(0.0, result);
    }

}
