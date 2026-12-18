package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    @DisplayName("add: эерэг тоонууд")
    void addPositive() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    @DisplayName("add: сөрөг тоо")
    void addNegative() {
        assertEquals(-1, calc.add(2, -3));
    }

    @Test
    @DisplayName("subtract: энгийн тохиолдол")
    void subtractBasic() {
        assertEquals(4, calc.subtract(7, 3));
    }

    @Test
    @DisplayName("subtract: үр дүн сөрөг")
    void subtractNegativeResult() {
        assertEquals(-4, calc.subtract(3, 7));
    }

    @Test
    @DisplayName("multiply: эерэг тоонууд")
    void multiplyPositive() {
        assertEquals(12, calc.multiply(3, 4));
    }

    @Test
    @DisplayName("multiply: 0-ээр үржих (зааг утга)")
    void multiplyByZero() {
        assertEquals(0, calc.multiply(7, 0));
        assertEquals(0, calc.multiply(0, -7));
    }

    @Test
    @DisplayName("multiply: нэг сөрөг, хоёр сөрөг")
    void multiplyNegative() {
        assertEquals(-12, calc.multiply(-3, 4));
        assertEquals(12, calc.multiply(-3, -4));
    }

    @Test
    @DisplayName("multiply: 1 бол нэгж элемент")
    void multiplyByOne() {
        assertEquals(-9, calc.multiply(-9, 1));
    }

    // TODO (PR #1): divide-ын тестүүд нэмэх
    //   - divide(10, 2) == 5
    //   - divide(x, 0) -> IllegalArgumentException (assertThrows)
}
