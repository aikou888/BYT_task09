package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Your tests for the Calculator class.
 * <p>
 * Write at least one test for every rule in the specification (the JavaDoc in Calculator.java).
 * Above every test, write a short comment explaining WHY you test this case.
 */
class CalculatorTest {

    private static final double DELTA = 1e-9;

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    // Example "happy path" test: adding two positive numbers.
    @Test
    void addReturnsSumOfTwoPositiveNumbers() {
        assertEquals(5.0, calculator.add(2.0, 3.0), DELTA);
    }

    // TODO: write your tests here
}
