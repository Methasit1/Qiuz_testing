import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class TestcaseValidation {

    private Calculator calc;

    @Before
    public void setUp() {
        calc = new Calculator();
    }

    @Test(expected = IllegalArgumentException.class)
    public void validate() {
        calc.validate(69, 40);
    }
}