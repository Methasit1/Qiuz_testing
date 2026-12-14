import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

class Testcase {

    private Calculator calc;

    @Before
    public void setUp() {
        calc = new Calculator();
    }

    @Test(expected = IllegalArgumentException.class)
    public void test_to_systolic() {
        calc.;
    }
}