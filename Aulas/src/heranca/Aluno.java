package heranca;

public class Aluno extends Pessoa{
	int matricula;
	String curso;	
	
	public void matricular(String curso) { 
		System.out.println("O aluno "
				+ "foi matriculado no curso" + curso); 
	}
}
