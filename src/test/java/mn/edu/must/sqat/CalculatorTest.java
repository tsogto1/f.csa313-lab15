package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertAll;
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
    @DisplayName("multiply: хоёр эерэг тоо")
    void multiplyPositive() {
        assertEquals(12, calc.multiply(3, 4));
    }

    @Test
    @DisplayName("multiply: хасах нэгээр үржүүлэх")
    void multiplyByMinusOne() {
        assertEquals(-7, calc.multiply(7, -1));
    }

    @Test
    @DisplayName("multiply: тэгээр үржүүлэх")
    void multiplyByZero() {
        assertEquals(0, calc.multiply(7, 0));
    }

    @Test
    @DisplayName("multiply: нэгээр үржүүлэх")
    void multiplyByOne() {
        assertEquals(7, calc.multiply(7, 1));
    }

    @Test
    @DisplayName("multiply: хоёр сөрөг тоо")
    void multiplyTwoNegatives() {
        assertEquals(12, calc.multiply(-3, -4));
    }

    @Test
    @DisplayName("multiply: int төрлийн захын утгуудыг нэгээр үржүүлэх")
    void multiplyIntLimitsByOne() {
        assertAll(
                () -> assertEquals(Integer.MIN_VALUE, calc.multiply(Integer.MIN_VALUE, 1)),
                () -> assertEquals(Integer.MAX_VALUE, calc.multiply(Integer.MAX_VALUE, 1))
        );
    }

    @Test
    @DisplayName("multiply: int төрлийн дээд хязгаарыг хоёроор үржүүлэхэд -2 гарна")
    void multiplyOverflowWraps() {
        assertEquals(-2, calc.multiply(Integer.MAX_VALUE, 2));
    }

    @Test
    @DisplayName("divide: үлдэгдэлгүй хуваах")
    void divideEvenly() {
        assertEquals(5, calc.divide(10, 2));
    }

    @Test
    @DisplayName("divide: сөрөг ноогдворыг тэг рүү таслах")
    void divideTruncatesTowardZero() {
        assertEquals(-3, calc.divide(-7, 2));
    }

    @Test
    @DisplayName("divide: хасах нэгээр хуваах")
    void divideByMinusOne() {
        assertEquals(-7, calc.divide(7, -1));
    }

    @Test
    @DisplayName("divide: нэгээр хуваах")
    void divideByOne() {
        assertEquals(7, calc.divide(7, 1));
    }

    @Test
    @DisplayName("divide: тэгийг тэгээс ялгаатай тоонд хуваах")
    void divideZeroByNonZero() {
        assertEquals(0, calc.divide(0, 2));
    }

    @Test
    @DisplayName("divide: int төрлийн захын утгуудыг нэгээр хуваах")
    void divideIntLimitsByOne() {
        assertEquals(Integer.MIN_VALUE, calc.divide(Integer.MIN_VALUE, 1));
        assertEquals(Integer.MAX_VALUE, calc.divide(Integer.MAX_VALUE, 1));
    }

    @Test
    @DisplayName("divide: тэгээр хуваахад алдаа шидэх")
    void divideByZeroThrowsException() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () -> calc.divide(7, 0));
        assertEquals("0-д хуваах боломжгүй", error.getMessage());
    }

    @Test
    @DisplayName("divide: int төрлийн доод хязгаарыг хасах нэгээр хуваахад утга хэвээр үлдэнэ")
    void divideMinValueByMinusOneOverflows() {
        assertEquals(Integer.MIN_VALUE, calc.divide(Integer.MIN_VALUE, -1));
    }

        @Test
    @DisplayName("percentOf: энгийн хувь тооцоолох")
    void percentOfBasic() {
        assertEquals(25.0, calc.percentOf(50, 200), 1e-9);
    }

    @Test
    @DisplayName("percentOf: хуваагч тэг үед тэг буцаах")
    void percentOfZeroDenominatorReturnsZero() {
        assertEquals(0.0, calc.percentOf(5, 0), 1e-9);
    }

    @Test
    @DisplayName("percentOf: сөрөг тооны хувь тооцоолох")
    void percentOfNegative() {
        assertEquals(-25.0, calc.percentOf(-1, 4), 1e-9);
    }
}
