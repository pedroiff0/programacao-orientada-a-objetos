package figura;

public class Quadrado extends Figura{

	private double lado;
	
	public Quadrado(double lado) {
		super("Quadrado");
		if (lado<=0) {
			throw new IllegalArgumentException("Valor do lado inválido");
		}
		this.lado=lado;
	}

	@Override
	public double calcularArea() {
		return lado * lado;
	}
	
	@Override
	public double calcularPerimetro() {
		return 4*lado; 
	}
	
	public double calcularDiagonal() {
		return lado * Math.sqrt(2);
	}
	
	public double calcularAreaCirculoInscrito() {
		return Math.PI * Math.pow(lado/2,2);
	}
	
	public double calcularAreaCirculoCircunscrito() {
		return Math.PI * Math.pow(calcularDiagonal()/2, 2);
	}
	
	@Override
	public String toString() {
		return super.toString() + "\nLado:" + lado + 
				"\nDiagonal: " + calcularDiagonal() +
				"\nÁrea do Círculo Inscrito: " + calcularAreaCirculoInscrito() +
				"\nÁrea do Círculo Circunscrito: " + calcularAreaCirculoCircunscrito(); 
	}
	
	
}
