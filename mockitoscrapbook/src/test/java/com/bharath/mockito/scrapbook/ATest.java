package com.bharath.mockito.scrapbook;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class ATest {
	@Mock
	B b;
	private A a;

	@BeforeEach
	public void setup(){
		MockitoAnnotations.initMocks(this);
		a = new A(b);
	}

	@Test
	public void usesVoidMethodShouldCallTheVoidMethod() throws Exception {
//		explicitely stubbing void methods
		doNothing().when(b).voidmethod();
		assertEquals(1,a.usesVoidMethod());
		verify(b).voidmethod();

	}

	public void testConsecutiveCalls() throws Exception {
		doNothing().doThrow(Exception.class).when(b).voidmethod();
		a.usesVoidMethod();
	}
	@Test
	public void testConsecutiveCalls2() throws Exception {
		doNothing().doThrow(Exception.class).when(b).voidmethod();
		a.usesVoidMethod();
		verify(b).voidmethod();
		a.usesVoidMethod();
	}

}
