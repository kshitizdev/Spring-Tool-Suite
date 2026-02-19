//package com.lcdw.test.services;
//
//import junit.framework.Assert;
//import org.junit.AfterClass;
//import org.junit.Before;
//import org.junit.BeforeClass;
//import org.junit.Test;
//
//import java.util.Date;
//
//public class CalculatorServiceTest {
//
//    int counter=0;
//
//    //@BeforeClass: agar test case run hone se phle kuch chalana ho to
//    @BeforeClass
//    public static void init(){
//        System.out.println("before all test cases");
//        System.out.println("started test: " + new Date());
////      used for situation like connection open/ file open
//    }
//
////    har test case ke phle before wala method chalega
//    @Before
//    public void beforeEach(){
//        System.out.println("Before Each test case");
//        counter=0;
//    }
//
//    //test method of addTwoNumbers
//    @Test(timeout = 3000)
//    public void addTwoNumbersTest(){
//        for (int i =1; i<=20; i++){
//            counter+=i;
//        }
//        System.out.println("test for addTwoNumbers");
//        int result = CalculatorService.addTwoNumbers(12,45);
//        int expected = 57;
//        System.out.println("counter after test case : "+ counter);
//        Assert.assertEquals(expected, result);
//
//    }
////    actual result and expected result should match
////    @Test: kisi method ke upar... jaha se testing execute hogi
//    @Test
//    public void sumAnyNumberTest(){
//        for (int i =1; i<=20; i++){
//            counter+=i;
//        }
//        System.out.println("test for anyTwoNumbers");
//        int result = CalculatorService.sumAnyNumbers(2,7,8,9);
//        int expected = 26;
//        System.out.println("counter after second test case : "+ counter);
//        Assert.assertEquals(expected, result);
//
//    }
////    saare test cases execute hone ke baad yeh chalega
//    @AfterClass
//    public static void cleanUp(){
//        System.out.println("after all test cases");
//        System.out.println("end test cases " + new Date());
//    }
//
//}
//
//
