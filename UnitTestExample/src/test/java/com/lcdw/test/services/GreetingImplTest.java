package com.lcdw.test.services;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GreetingImplTest {

    @Test
    public void greetShouldReturnAValidOutput(){
        Greeting greeting = new GreetingImpl();
        String result = greeting.greet(" junit");
        assertNotNull(result);
        assertEquals("hello junit",  result);

    }




}