package com.tnsif.testingpgms;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class CalculatorTest {
	@Test
	void additionTest() {
		Calculator c = new Calculator();

		int result = c.add(10, 20);
		System.out.println("addition result: " + result);

		assertEquals(30, result);
	}
}
