package com.tnsif.testingpgms;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class ShoppingCartTest {

	@Test
	void testCartTotal() {
		// 1. Array of product prices in the cart
		double[] productPrices = { 500.0, 1200.5, 300.0 };

		// 2. Simple loop to calculate the total amount
		double actualTotal = 0;
		for (double price : productPrices) {
			actualTotal += price;
		}

		// 3. What we expect the total to be (500 + 1200.5 + 300 = 2000.5)
		double expectedTotal = 2000.5;

		// 4. Assert that they match
		assertEquals(expectedTotal, actualTotal, 0.001);
	}
}
