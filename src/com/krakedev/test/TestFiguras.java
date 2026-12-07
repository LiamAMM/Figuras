package com.krakedev.test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Triangulo;

public class TestFiguras {

	public static void main(String[] args) {
		// Figura figura = new Figura("Figura", "Azul");
		Cuadrado cuadrado = new Cuadrado("Cuadrado", "Rojo", 5);
		Triangulo triangulo = new Triangulo("Triangulo", "Verde", 3);

		// System.out.println(figura);
		System.out.println(cuadrado);
		System.out.println(triangulo);
	}

}
