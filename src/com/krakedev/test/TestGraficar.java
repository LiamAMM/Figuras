package com.krakedev.test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Figura;
import com.krakedev.figuras.Graficador;
import com.krakedev.figuras.Hexagono;
import com.krakedev.figuras.Rectangulo;
import com.krakedev.figuras.Triangulo;
import com.krakedev.figuras.TrianguloRectangulo;

public class TestGraficar {

	public static void main(String[] args) {
		Graficador graficador = new Graficador();

		Figura f1 = new Cuadrado("CUADRADO", "ROJO", 5);
		Figura f2 = new Rectangulo("RECTANGULO", "AZUL", 4, 6);
		Figura f3 = new Triangulo("TRIANGULO", "VERDE", 3);
		Figura f4 = new TrianguloRectangulo("TRIANGULO RECTANGULO", "AMARILLO", 3, 4);
		Figura f5 = new Hexagono("HEXAGONO", "NARANJA", 2);

		graficador.graficar(f1);
		graficador.graficar(f2);
		graficador.graficar(f3);
		graficador.graficar(f4);
		graficador.graficar(f5);
	}

}
