import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class GradeCalculatorTest {

    private GradeCalculator calc;

    @Before
    public void setUp() {
        calc = new GradeCalculator();
    }

    @Test
    public void testCalculateTotal_ValidCases() {
        assertEquals(20.0, calc.calculateTotal(0.0, 20.0), 0.001);
        assertEquals(50.0, calc.calculateTotal(30.0, 20.0), 0.001);
        assertEquals(80.0, calc.calculateTotal(60.0, 20.0), 0.001);
        assertEquals(30.0, calc.calculateTotal(30.0, 0.0), 0.001);
        assertEquals(70.0, calc.calculateTotal(30.0, 40.0), 0.001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCalculateTotal_ClassworkBelowMin() {
        calc.calculateTotal(-0.1, 20.0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCalculateTotal_ClassworkAboveMax() {
        calc.calculateTotal(60.1, 20.0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCalculateTotal_ExamBelowMin() {
        calc.calculateTotal(30.0, -0.1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCalculateTotal_ExamAboveMax() {
        calc.calculateTotal(30.0, 40.1);
    }

    @Test
    public void testToGrade_ValidCases() {
        assertEquals(Grade.F, calc.toGrade(0.0));
        assertEquals(Grade.F, calc.toGrade(49.9));
        assertEquals(Grade.D, calc.toGrade(50.0));
        assertEquals(Grade.D, calc.toGrade(59.9));
        assertEquals(Grade.C, calc.toGrade(60.0));
        assertEquals(Grade.C, calc.toGrade(69.9));
        assertEquals(Grade.B, calc.toGrade(70.0));
        assertEquals(Grade.B, calc.toGrade(79.9));
        assertEquals(Grade.A, calc.toGrade(80.0));
        assertEquals(Grade.A, calc.toGrade(100.0));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testToGrade_TotalBelowMin() {
        calc.toGrade(-0.1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testToGrade_TotalAboveMax() {
        calc.toGrade(100.1);
    }
}