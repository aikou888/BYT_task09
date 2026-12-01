package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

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

    //Addition
    @ParameterizedTest
    @CsvSource({
            "2.0, 3.0, 5.0", "-2.0, -3.0, -5.0", "-5.0, 3.0, -2.0", "0.0, 0.0, 0.0", "0.1, 0.2, 0.3"
    })
    void addReturnsSum(double a, double b, double expected) {
        assertEquals(expected, calculator.add(a, b), DELTA);
    }




    //Substraction
    @ParameterizedTest
    @CsvSource({
            "5.0, 3.0, 2.0", "3.0, 5.0, -2.0", "-5.0, -3.0, -2.0", "0.0, 5.0, -5.0", "0.3, 0.1, 0.2"
    })
    void subtractReturnsDifference(double a, double b, double expected) {
        assertEquals(expected, calculator.subtract(a, b), DELTA);
    }




    //Multiplication
    @ParameterizedTest
    @CsvSource({
            "3.0, 4.0, 12.0", "-3.0, 4.0, -12.0", "-3.0, -4.0, 12.0", "5.0, 0.0, 0.0", "0.5, 0.2, 0.1"
    })
    void multiplyReturnsProduct(double a, double b, double expected) {
        assertEquals(expected, calculator.multiply(a, b), DELTA);
    }





    //Division
    @ParameterizedTest
    @CsvSource({
            "7.0, 2.0, 3.5", "2.0, 4.0, 0.5", "-7.0, 2.0, -3.5", "-8.0, -2.0, 4.0", "0.0, 5.0, 0.0"
    })
    void divideReturnsQuotient(double a, double b, double expected) {
        assertEquals(expected, calculator.divide(a, b), DELTA);
    }



    //Testing the fact that 0/0 throws IllegakArgumentException
    @Test
    void divideZeroByZeroThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(0.0, 0.0));
    }


    //Testing the fact that dividing a number by zero throws IllegalArgumentException
    @Test
    void divideByZeroThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(5.0, 0.0));
    }





    //Power
    @ParameterizedTest
    @CsvSource({
            "2.0, 3, 8.0", "5.0, 0, 1.0", "-5.0, 0, 1.0", "-2.0, 3, -8.0", "-2.0, 2, 4.0", "2.0, -2, 0.25", "-2.0, -3, -0.125", "0.0, 3, 0.0"
    })
    void powerReturnsResult(double base, int exponent, double expected) {
        assertEquals(expected, calculator.power(base, exponent), DELTA);
    }

    //Testing the fact that raising zero to a negative is impossible and throws IllegalArgumentException
    @Test
    void powerZeroToNegativeExponentThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.power(0.0, -1));
    }





    //SQRT
    @ParameterizedTest
    @CsvSource({
            "16.0, 4.0", "0.0, 0.0", "2.0, 1.4142135623730951", "0.25, 0.5"
    })
    void sqrtReturnsSquareRoot(double x, double expected) {
        assertEquals(expected, calculator.sqrt(x), DELTA);
    }

    //Testing the fact that having a negative number under a sqaure root throws IllegalArgumentException
    @Test
    void sqrtOfNegativeNumberThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.sqrt(-1.0));
    }




    //Factorial
    @ParameterizedTest
    @CsvSource({
            "0, 1", "1, 1", "5, 120", "13, 6227020800", "20, 2432902008176640000"
    })
    void factorialReturnsResult(int n, long expected) {
        assertEquals(expected, calculator.factorial(n));
    }

    //Testing the fact that factorial of a negative number throws IllegalArgumentException.
    @Test
    void factorialOfNegativeNumberThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(-1));
    }

    //Testing that factorial overflowing long n >= 21 throws ArithmeticException.
    @Test
    void factorialOverflowThrowsArithmeticException() {
        assertThrows(ArithmeticException.class, () -> calculator.factorial(21));
    }




    // Example "happy path" test: adding two positive numbers.
    @Test
    void addReturnsSumOfTwoPositiveNumbers() {
        assertEquals(5.0, calculator.add(2.0, 3.0), DELTA);
    }

}
