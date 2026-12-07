package figura;

public class Triangulo extends Figura {
	private double lado1;
	private double lado2;
	private double lado3;
	
	public Triangulo(double lado1, double lado2, double lado3) {
		super("Triângulo");
		
		if (lado1<=0 || lado2 <= 0 || lado3 <=0 || validarExistencia()) {
			throw new IllegalArgumentException("Uma das medidas inválido");
		}
		
		this.lado1 = lado1;
		this.lado2 = lado2;
		this.lado3 = lado3;
	}
	
	private boolean validarExistencia() {
		if (lado1 + lado2 <= lado3) {
			return false;
		}
		else if (lado1 + lado3 <= lado2) {
			return false;
		}
		else if (lado3 + lado2 <= lado1) {
			return false;
		}
		else
			return true;
	}
	
	public String obterClassificacao() {
		if (lado1 == lado2 && lado2 == lado3) {
			return "Equilátero";
		} else if (lado1 != lado2 && lado1 != lado3 && lado2 != lado3) {
			return "Escaleno";
		} else {
			return "Isósceles";
		}
	}
	
	
	@Override
	public double calcularArea() {
		double semi = calcularPerimetro()/2; 
		double formula = semi * (semi - lado1) * (semi - lado2) * (semi - lado3); 
		return Math.sqrt(formula);
	}
	
	@Override
	public double calcularPerimetro() {
		return lado1+lado2+lado3; 
	}
	
	@Override
	public String toString() {
		return super.toString() + 
				"\nClassificação: " + obterClassificacao(); 
	}
	
}
