package com.krakedev.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Figura;
import com.krakedev.figuras.Hexagono;
import com.krakedev.figuras.Rectangulo;
import com.krakedev.figuras.Triangulo;
import com.krakedev.figuras.TrianguloRectangulo;

public class TestPerimetro {

	@Test
	public void perimetroDelCuadrado() {
		Figura cuadrado = new Cuadrado("Cuadrado", "Rojo", 5);

		assertEquals(20, cuadrado.calcularPerimetro(), 0.0001);
	}

	@Test
	public void perimetroDelRectangulo() {
		Figura rectangulo = new Rectangulo("Rectangulo", "Azul", 4, 6);

		assertEquals(20, rectangulo.calcularPerimetro(), 0.0001);
	}

	@Test
	public void perimetroDelTriangulo() {
		Figura triangulo = new Triangulo("Triangulo", "Verde", 3);

		assertEquals(9, triangulo.calcularPerimetro(), 0.0001);
	}

	@Test
	public void perimetroDelTrianguloRectangulo() {
		Figura trianguloRectangulo = new TrianguloRectangulo("TrianguloRectangulo", "Amarillo", 3, 4);

		assertEquals(12, trianguloRectangulo.calcularPerimetro(), 0.0001);
	}

	@Test
	public void perimetroDelHexagono() {
		Figura hexagono = new Hexagono("Hexagono", "Naranja", 2);

		assertEquals(12, hexagono.calcularPerimetro(), 0.0001);
	}
}
