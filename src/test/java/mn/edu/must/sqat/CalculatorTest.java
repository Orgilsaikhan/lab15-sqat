package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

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
    @DisplayName("multiply: 0-ээр үржихэд 0")
    void multiplyByZero() {
        assertEquals(0, calc.multiply(7, 0));
    }

    @Test
    @DisplayName("multiply: нэг үржигдэхүүн сөрөг")
    void multiplyByNegative() {
        assertEquals(-12, calc.multiply(-3, 4));
    }

    @Test
    @DisplayName("multiply: сөрөг хоёр тоо эерэг болно")
    void multiplyTwoNegatives() {
        assertEquals(12, calc.multiply(-3, -4));
    }

    @Test
    @DisplayName("divide: үлдэгдэлгүй хуваалт")
    void divideExact() {
        assertEquals(5, calc.divide(10, 2));
    }

    @Test
    @DisplayName("divide: үлдэгдэлтэй хуваалт таслагдана")
    void divideTruncates() {
        assertEquals(3, calc.divide(7, 2));
    }

    @Test
    @DisplayName("divide: сөрөг тоог 0-ийн зүг таслана, -4 биш -3")
    void divideNegativeTruncatesTowardZero() {
        assertEquals(-3, calc.divide(-7, 2));
    }

    @Test
    @DisplayName("divide: 0-ийг хуваахад 0")
    void divideZeroDividend() {
        assertEquals(0, calc.divide(0, 5));
    }

    @Test
    @DisplayName("divide: 0-д хуваахад exception, мессеж нь спецификацийнх")
    void divideByZeroThrows() {
        IllegalArgumentException e =
            assertThrows(IllegalArgumentException.class, () -> calc.divide(1, 0));
        assertEquals("0-д хуваах боломжгүй", e.getMessage());
    }

    @Test
    @DisplayName("divide: хуваагч сөрөг бол 0-ийн зүг таслана")
    void divideByNegativeDivisor() {
        assertEquals(-3, calc.divide(7, -2));
    }

    @Test
    @DisplayName("divide: хоёулаа сөрөг бол үр дүн эерэг")
    void divideTwoNegatives() {
        assertEquals(3, calc.divide(-7, -2));
    }

    @Test
    @DisplayName("divide: int-ийн ирмэг, MIN_VALUE / -1 халина")
    void divideMinValueByMinusOneOverflows() {
        assertEquals(Integer.MIN_VALUE, calc.divide(Integer.MIN_VALUE, -1));
    }

    @Test
    @DisplayName("percentOf: бутархай хувь таслагдахгүй")
    void percentOfKeepsFraction() {
        assertEquals(12.5, calc.percentOf(25, 200), 1e-9);
    }

    @Test
    @DisplayName("percentOf: 100%-иас их")
    void percentOfAboveHundred() {
        assertEquals(150.0, calc.percentOf(3, 2), 1e-9);
    }

    @Test
    @DisplayName("percentOf: сөрөг хувь")
    void percentOfNegative() {
        assertEquals(-50.0, calc.percentOf(-1, 2), 1e-9);
    }

    @Test
    @DisplayName("percentOf: b == 0 үед 0")
    void percentOfZeroBase() {
        assertEquals(0.0, calc.percentOf(5, 0), 1e-9);
    }
}
