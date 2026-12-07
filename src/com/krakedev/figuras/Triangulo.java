package com.krakedev.figuras;

public class Triangulo extends Figura {
	private int lado;

	public Triangulo(String nombre, String color, int lado) {
		super(nombre, color);
		this.lado = lado;
	}

	public int getLado() {
		return lado;
	}

	public void setLado(int lado) {
		this.lado = lado;
	}

	@Override
	public int calcularPerimetro() {
		return 3 * lado;
	}

	@Override
	public double calcularArea() {
		return (Math.sqrt(3) * lado * lado) / 4;
	}

}
