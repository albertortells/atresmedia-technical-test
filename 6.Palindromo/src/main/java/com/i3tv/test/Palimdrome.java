package com.i3tv.test;

import java.util.Locale;

public class Palimdrome {
	
	public static void main(String[] args) {
	}

	/**
	 * Este método debe devolver true en caso de que la cadena recibida sea
	 * palíndroma. Devolverá false en cualquier otro caso.
	 * Dispones de un test para validar el resultado.
	 * 
	 * @param s
	 * @return
	 */
	public static boolean isPalindrome(String s) {
		/*
		 * Definición Un palíndromo es una palabra, número o frase que se lee
		 * igual hacia adelante que hacia atrás. Ejemplos de palíndromos:
		 * "a esa paloma ese amo la pasea" "arenera"
		 */
		boolean isIt = true;
		char[] trim = s.toLowerCase(Locale.ROOT).replaceAll("\\s+", "").toCharArray();
		int lastPos = trim.length-1;
		for (int i = 0; i < trim.length; i++) {
			if(trim[i] != trim[lastPos]) {
				isIt = false;
			}
			lastPos--;
		}
		return isIt;
	}
}
