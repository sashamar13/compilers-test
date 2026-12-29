package tests;

import org.example.Calculator;
import org.junit.jupiter.api.*;

import java.time.Duration;

////public class MainTest {
//    Calculator calculator;
//    @BeforeEach
//    public void beforeEach () {
//        System.out.println("Запуск перед каждым тестом");
//        calculator = new Calculator();
//    }
//    @Test
//    public void myTest () {
//        int sum = calculator.sum(10,20);
////        Assertions.assertEquals(20, sum, "Фактическое число не совпадает с ожидаемым");
//        Assertions.assertTrue(sum > 0);
//        Assertions.assertNotNull(calculator);
//        Assertions.assertTimeout(Duration.ofSeconds(5),()->{
//            System.out.println("Запуск теста");
//            Thread.sleep(1000);
//        });
//        Assertions.assertThrows(RuntimeException.class, ()->{
//            System.out.println(10 / 0);
//        });
//        Assertions.assertDoesNotThrow(()->{
//            throw new RuntimeException("Собственная ошибка");
//        });
//
//    }
//    @Test
//    public void myTest2 () {
//        System.out.println("Запуск второго теста");
//    }
//    @AfterEach
//    public void afterEach () {
//        System.out.println("Запуск после каждого теста");
//    }
//    @AfterAll
//    public static void afterAll () {
//        System.out.println("Запуск после всех тестов");
//    }
//}
