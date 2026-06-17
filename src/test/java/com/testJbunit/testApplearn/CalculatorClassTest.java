package com.testJbunit.testApplearn;


import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInfo;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import com.testJbunit.testApplearn.controller.CalculatorClass;

public class CalculatorClassTest {

     private CalculatorClass calculator;


     
    /* 
        // Arrange 
        Calculator c = new Calculator();

        // Act 
        int result = c.add(2, 3);

        // Assert 
        assertEquals(5, result);
    */


    @BeforeAll
    static void beforeAll() {
        System.out.println("=============The test is starting==================");
    }
   


    @BeforeEach
    void init(TestInfo testInfo) {
        System.out.println("Starting: " + testInfo.getDisplayName());
        //Arrange
            calculator = new CalculatorClass(2, 3);
    }

    

    @Test
    void testAdd() {
       //Act
        int result = calculator.add(2,3);
        //Assert
        assertEquals(5, result);
    }


    @ParameterizedTest
    @CsvSource({
        "2, 3, 5",
        "5, 7, 12",
        "-1, 1, 0",
        "0, 0, 0"
    })
    void testAddAndTestMultiResult(int a, int b, int expected) {
        int result = calculator.add(a, b);
        assertEquals(expected, result);
    }

    @Test
    void testStatus() {
        calculator.add(7, 3);
        assertTrue(calculator.status());
    }

    @Test
    void testStatusWithNegativeResult() {
        calculator.add(-7, 3);
        assertTrue(!calculator.status());
    }

    @Test 
    void testDescriptionNotNull(){
        assertNotNull(calculator.description());
    }

    @Test
    void testNameShouldBeNull(){
        assertNull(calculator.name());
    }

    @Test
    void testAddWithNegativeNumbers() {
        int result = calculator.add(-2, -3);
        assertEquals(-5, result);
    }

    @Test
    void testAddMultiple() {
        int result = calculator.add(2, 3);
        assertAll(
            () -> assertEquals(5, result),
            () -> assertTrue(result > 0)
        );
    }

    @Test
    void testReturnAnExceptionWhenDividingByZero() {
        ArithmeticException exception = assertThrows(
            ArithmeticException.class,
            () -> calculator.divide(10, 0)
        );
        assertEquals("Division by zero is not allowed", exception.getMessage());
    }

    @AfterEach
    void tearDown(TestInfo testInfo) {
          System.out.println("Ending: " + testInfo.getDisplayName());
    }


    @AfterAll
    static void afterAll() {
        System.out.println("=============The test is ending==================");
    }

}
