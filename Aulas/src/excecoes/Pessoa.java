package excecoes;

public class Pessoa {

	private String cpf;
	
	public Pessoa (String cpf) {
		if (!validarCpf(cpf)) {
			throw new IllegalArgumentException("CPF Inválido");
		}
		this.cpf = cpf;
	}
	
	public boolean validarCpf(String cpf) {
		return false;
	}
			
}
