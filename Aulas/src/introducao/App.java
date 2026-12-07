package introducao;

import java.util.*;

public class App {
    public static void main(String[] args) {

        List<Pessoa> pessoas = new ArrayList<>();
        
        Pessoa pessoa = new Pessoa("Maria", "987.654.321-00");

        pessoas.add(pessoa);
        pessoas.add(new Pessoa("João", "123.456.789-00"));
        
        for (int i = 0; i < pessoas.size(); i++) {
            Pessoa p = pessoas.get(i);
            System.out.println(p.nome);
        }

        for (Pessoa p : pessoas) {
            System.out.println(p.nome);
        }

        Map<String, Pessoa> pessoasMapa = new HashMap<>();

    }
}