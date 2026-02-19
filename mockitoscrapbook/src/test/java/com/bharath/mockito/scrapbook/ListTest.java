package com.bharath.mockito.scrapbook;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.Spy;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertSame;

public class ListTest {
    @Spy
    List<String> myList = new ArrayList<>();
    @BeforeEach
    public void init(){
        MockitoAnnotations.initMocks(this);
    }
    @Test
    public void test(){
        myList.add("Bharath");
        myList.add("kshitiz");

        Mockito.doReturn(3).when(myList).size();
        assertSame(3, myList.size());
    }


}

//for partial mocking we will use spy
