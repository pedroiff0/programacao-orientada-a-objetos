package quiz;

import java.util.List;

public class PerguntaUnica extends Pergunta{

	public PerguntaUnica(String enunciado, double valor) {
		super(enunciado, valor);
	}

	@Override
	public void adicionarAlternativa(String enunciado, boolean correta) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void verificarResposta(List<Integer> opcoes) {
		// TODO Auto-generated method stub	
	}

}
