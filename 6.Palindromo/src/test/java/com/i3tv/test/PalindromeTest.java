package com.i3tv.test;

import junit.framework.TestCase;

import org.junit.Test;

public class PalindromeTest {

	/**
	 *  Completa las pruebas que le falten al test para validar todos los casos.
	 */
	@Test
	public void passed() {
		TestCase.assertFalse(Palimdrome.isPalindrome("Hola Mundo"));
		TestCase.assertTrue(Palimdrome.isPalindrome("12321"));
		TestCase.assertFalse(Palimdrome.isPalindrome("12345"));
		TestCase.assertTrue(Palimdrome.isPalindrome("abccba"));
		TestCase.assertTrue(Palimdrome.isPalindrome("abcba"));
		TestCase.assertTrue(Palimdrome.isPalindrome("a esa paloma ese amo la pasea"));
		TestCase.assertTrue(Palimdrome.isPalindrome("Anita lava la tina"));
		TestCase.assertTrue(Palimdrome.isPalindrome(""));
		TestCase.assertFalse(Palimdrome.isPalindrome("No Puede serLo"));
	}

}
