package com.bharath.maven.calculator.calculator;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

@RunWith()
public class CalculatorImplTest {

	int num1;
	int num2;
	int expectedResult;
	public CalculatorImplTest(int num1, int num2, int result){
		this.num1 = num1;
		this.num2 = num2;
		this.expectedResult = result;
	}

	public static Collection<Integer[]> data(){
		return Arrays.asList(new Integer[][]{{-1,2,1}, {1,2,3}, {6,7,13}});
	}

	@Test
	public void addShouldReturnAResult() {
		Calculator c = new CalculatorImpl();
		int result = c.add(num1, num2);
		assertEquals(30, result);


	}

}
