package tests.data;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestCalc {
    @ParameterizedTest
    @CsvSource({
            "2, 3, 5",
            "0, 7, 7",
            "-4, 4, 0",
            "-3, -2, -5"})
    public void testAddition(int a, int b, int c) {
        Calculator calc = new Calculator();
        int sum = calc.add(a, b);
        System.out.println(a + " + " + b + " = " + sum);
        Assertions.assertEquals(c, sum);


    }
}