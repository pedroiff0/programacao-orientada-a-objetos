package animais;

import java.util.ArrayList;
import java.util.List;

public class Main {

	public static void main(String[] args) {
		
		List<Animal> animais = new ArrayList<>();
		List<Voador> voadores = new ArrayList<>();
		List<Nadador> nadadores= new ArrayList<>();
		
		Pato p = new Pato("Psyduck");
		Morcego m = new Morcego("Zubat");
		
		
		animais.add(p);
		animais.add(m);
		
		voadores.add(p);
		voadores.add(m);
		
		nadadores.add(p);

		for (Voador voador : voadores) {
			voador.voar();
		}
		for (Nadador nadador : nadadores) {
			nadador.nadar();
		}
	}
	
}
