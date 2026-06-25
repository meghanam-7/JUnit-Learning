package com.tnsif.testingpgms;

import static org.junit.Assert.assertFalse;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class AgeTest {
	@ParameterizedTest
	@ValueSource(ints = { 18, 21, 23, 34, 15, 26 })

	void agetest(int age) {
		boolean result = age >= 18;
		System.out.println(age + " eligible " + result);

		// assertTrue(result);
		assertFalse(result);
	}
}
