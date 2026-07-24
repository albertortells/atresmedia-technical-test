/**
 * 
 */
package com.i3tv.test;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.concurrent.atomic.AtomicInteger;

public class MainServlet extends HttpServlet {

	private static final long serialVersionUID = 4884978731059079399L;
	private final AtomicInteger contador = new AtomicInteger(0);

	/*
	 * En este ejercicio se debe cumplir: 
	 * 1. El servlet debe recibir peticiones GET en la url: http://localhost:8080/
	 * 2. Debe contar cada petición y devolver el valor actual.
	 */

	@Override
	protected void doGet(HttpServletRequest request,
	                     HttpServletResponse response)
			throws IOException {

		int valorActual = contador.incrementAndGet();

		response.setContentType("text/plain");
		PrintWriter out = response.getWriter();
		out.println(valorActual);
	}
}
