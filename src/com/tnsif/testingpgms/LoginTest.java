package com.tnsif.testingpgms;

import static org.junit.Assert.assertTrue;

import org.junit.jupiter.api.Test;

public class LoginTest {
	@Test
	void Login() {
		LoginService l = new LoginService();

		boolean result = l.login("admin", "1234");
		System.out.println("login status: " + result);

		assertTrue(result);
	}
}
