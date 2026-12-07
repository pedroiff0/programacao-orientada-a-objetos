package figura;

public abstract class Figura {

	private String nome;
	
	public Figura(String nome) {
		if (nome.isBlank()) {
			throw new IllegalArgumentException(
					"Não é permitida a criação de figuras sem nome"
					);
			
		}
		
		this.nome = nome;
	}
	
	public abstract double calcularArea();
	
	public abstract double calcularPerimetro();
	
	@Override
	public String toString() {
		return "Nome :" + nome + 
				"\n Área: " + calcularArea() + 
				"\n Perímetro " + calcularPerimetro();
	}	
}
