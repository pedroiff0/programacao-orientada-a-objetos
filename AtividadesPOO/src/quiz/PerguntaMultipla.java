package quiz;

import java.util.List;

public class PerguntaMultipla extends Pergunta {
	
	public PerguntaMultipla(String enunciado, double valor) {
		super(enunciado, valor);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void adicionarAlternativa(String enunciado, boolean correta) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void verificarResposta(List<Integer> opcoes) {
		// TODO Auto-generated method stub
		
	}
	
	public boolean isValida() {
		// TODO implementar
		return false;
	}
}