package com.lcdw.test;


import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.platform.runner.JUnitPlatform;
import org.junit.runner.RunWith;

@RunWith(JUnitPlatform.class)
class GreetingImplTest {
    Greeting greeting = new GreetingImpl();

    @BeforeEach
    public void setup(){
        System.out.println("before every method");

    }

    @Test
    public void greetShouldReturnAValidOutput(){
        System.out.println("greetshouldreturnavalidoutput");

        String result = greeting.greet(" junit");
        Assertions.assertEquals("hello junit", result);
    }

    @Test
    public void greetShouldThrowAnException_For_NameIsNull(){
        System.out.println("greet should throw an exception for name is null");

        Assertions.assertThrows(IllegalArgumentException.class, ()->{
            greeting.greet(null);
        });
    }


    @AfterEach
    public void tearDown(){
        System.out.println("teardown");
    }




}