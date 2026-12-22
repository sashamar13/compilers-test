package tests.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

public class TestPersonTest {
    @ParameterizedTest
    @MethodSource("tests.data.PersonData#getNames")
    public void ParamPersonTest (String name) {
        System.out.println(name);
    }
    @ParameterizedTest
    @CsvSource({"10,20", "30,40"})
    public void test (int a, int b) {
        System.out.println(a+b);
    }
}
