package com.tnsif.testingpgms;

import static org.junit.Assert.assertTrue;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class EmailTest {
	@ParameterizedTest
	@ValueSource(strings = { "user@gmail.com", "meg@gmail.com", "shingmail.com" })
	void emailtest(String email) {
		boolean result = email.contains("@");
		System.out.println("email test: " + result);

		assertTrue(result);
	}
}
