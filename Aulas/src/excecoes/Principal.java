package excecoes;

public class Principal {

	public static void main (String[] args) {
		
		try {
			Pessoa pessoa = new Pessoa("123");
		} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}
		System.out.println("Agora printa!");
	}
	
}
