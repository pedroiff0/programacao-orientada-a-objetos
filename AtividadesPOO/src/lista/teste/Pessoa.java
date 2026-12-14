package lista.teste;

import java.util.Objects;

public class Pessoa {
    private String nome;
    private String cpf;

    public Pessoa(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    // duas pessoas sao iguais quando tem o mesmo CPF
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Pessoa outra = (Pessoa) obj;
        return cpf.equals(outra.getCpf());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(cpf);
    }
}
