package com.lcdw.test.services;


import org.junit.jupiter.api.*;

public class CalculatorServiceTestUnit5 {

//    execute the logic before all test cases
//    used for connection open/ file open
    @BeforeAll
    public static void init(){
        System.out.println("this is single time logic");
    }

//    it will execute after all test cases execution completion
    @AfterAll
    public static void cleanup(){
        System.out.println("after all test case logic");
    }

    @BeforeEach
    public void eachTestCase(){
        System.out.println("before each");
    }

    @AfterEach
    public void afterTestCase(){
        System.out.println("after each");
    }

    @Test
    public void addTwoNumbersTest(){
        System.out.println("first test cases");
        int actualResult = CalculatorService.addTwoNumbers(12,12);
        int expectedResult = 24;

        Assertions.assertEquals(expectedResult, actualResult);
//      It will check if expected and actual results are same or not
    }

    @Test
    @Disabled
    public void addAnyNumbersTest(){
        System.out.println("Second Test Case");
        int actualResult = CalculatorService.sumAnyNumbers(12,1,2,3);
        int expectedResult = 18;
        Assertions.assertEquals(expectedResult, actualResult);

    }

    @Test
    @DisplayName("This is custom name")
    public void productTwoNumbersTest(){
        System.out.println("Third test case");
        int actualResult = CalculatorService.productTwoNumbers(12,12);
        int expectedResult = 144;
        Assertions.assertEquals(expectedResult, actualResult);
    }

//    @Tag()     tag krne ke lie
//    @Nested()   ek class ke andar dusri class means nested class ke lie
//    @TestFactory
}
