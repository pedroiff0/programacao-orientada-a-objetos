package figura;



public class Circulo extends Figura {
	private double raio;
	
	public Circulo(double raio) {
		super("Círculo");
		if (raio <= 0) {
			throw new IllegalArgumentException("Raio não pode ser negativo");
		}
		
		this.raio = raio;
	}
	
	
	@Override
	public double calcularArea() {
		return Math.PI * Math.pow(raio, 2);
	}
	
	@Override
	public double calcularPerimetro() {
		return 2*Math.PI*raio; 
	}
	
	public double calcularDiametro() {
		return 2 * raio;
	}
	
	public double calcularArco(double angulo) {
		return angulo/360 * calcularPerimetro();
	}
	
	@Override
	public String toString() {
		return super.toString() + "\nRaio: " + raio + 
				"\nDiâmetro: " + calcularDiametro();
	}
	
}
