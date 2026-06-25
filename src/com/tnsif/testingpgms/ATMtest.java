package com.tnsif.testingpgms;

import static org.junit.Assert.assertEquals;

import org.junit.jupiter.api.Test;

public class ATMtest {
	@Test
	void withdrawTest() {
		int balance = 10000;
		int withdraw = 3000;

		int remaining = balance - withdraw;


		System.out.println("remaining balance: " + remaining);

		assertEquals(9000, remaining);
	}
}
