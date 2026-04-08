package main.najah.test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.concurrent.TimeUnit;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Disabled;

import main.najah.code.Calculator;

@DisplayName(" Tests Calculator ")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestCalculator {
	
	@BeforeAll
	static void beforeAll() {
	    System.out.println("BeforeAll: setup complete");
	}
	
    Calculator calc;

	@BeforeEach
	void setUp() {
		calc = new Calculator();
		 System.out.println("BeforeEach: calculator created");
	}
	
	@AfterEach
	void tearDown() {
	    System.out.println("AfterEach: test finished");
	}
	
	@Test
	@Order(1)
	@DisplayName("Test Valid Addition")
	void TC_Valid1_Addition() {
	    assertEquals(6, calc.add(1, 2, 3));
	}
	
	@Test
	@Order(3)
	@DisplayName("Test Valid Division")
	void TC_Valid2_Division() {
	    assertEquals(5, calc.divide(10, 2));
	}
	
	@Test
	@Order(2)
	@DisplayName("Test Invalid Division")
	void TC_Invalid1_Division() {
	    assertThrows(ArithmeticException.class, () -> calc.divide(5, 0));
	}
	
	@Test
	@Order(5)
	@DisplayName("Test Valid Factorial")
	void TC_Valid3_Factorial() {
	    assertEquals(120, calc.factorial(5));
	}
	
	@Test
	@Order(4)
	@DisplayName("Test Invalid Factorial")
	void TC_Invalid2_Factorial() {
	    assertThrows(IllegalArgumentException.class, () -> calc.factorial(-1));
	}
	
	@ParameterizedTest
	@Order(6)
	@CsvSource({
	    "1, 2, 3, 6",
	    "5, 5, 5, 15",
	    "10, -2, 1, 9"
	})
	@DisplayName("Test Valid Addition Parameterized")
	void TC_Valid4_AdditionParameterized(int a, int b, int c, int expected) {
	    assertEquals(expected, calc.add(a, b, c));
	}
	
	@Test
	@Order(7)
	@Timeout(value = 1, unit = TimeUnit.SECONDS)
	@DisplayName("Test Valid Factorial Timeout")
	void TC_Valid5_FactorialTimeout() {
	    assertEquals(120, calc.factorial(5));
	}
	
	@Test
	@Disabled("Fix by changing expected result from 10 to 6")
	@DisplayName("Intentional failing test for addition")
	void TC_failing_Addition() {
	    assertEquals(10, calc.add(1, 2, 3));
	}
	
	@AfterAll
	static void afterAll() {
	    System.out.println("AfterAll: all calculator tests finished");
	}
}