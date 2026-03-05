import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CalculatorTest {

    @Test
    void testAdd() {
        Calculator calc = new Calculator();
        calc.add(1);
        assertEquals(1, calc.getResult());

        calc.add(2);
        assertEquals(3, calc.getResult());

        calc.add(-3);
        assertEquals(0, calc.getResult());
    }

    @Test
    void testSub() {
        Calculator calc = new Calculator();
        calc.sub(1);
        assertEquals(-1, calc.getResult());

        calc.sub(2);
        assertEquals(-3, calc.getResult());
    }

    @Test
    void testGetResult() {
        Calculator calc = new Calculator();

        assertEquals(0, calc.getResult());

        calc.add(1);
        assertEquals(1, calc.getResult());

        calc.add(1);
        assertEquals(2, calc.getResult());
    }

    @Test
    void testClear() {
        Calculator calc = new Calculator();

        calc.add(1);
        assertEquals(1, calc.getResult());

        calc.clear();
        assertEquals(0, calc.getResult());
    }

    @Test
    @DisplayName("should divide 5 with 2, resulting in 2.5")
    void testDiv() {
        Calculator calculator = new Calculator();

        calculator.add(5);

        calculator.divide(2);

        assertEquals(2.5, calculator.getResult());
    }

    @ParameterizedTest
    @ValueSource(ints = { 1, 2, 3, 5, 10, 200, 10000, -10 })
    void testWithValueSource(int argument) {
        assertTrue(argument > 0 && argument < 4, "Example not working");
    }
}
