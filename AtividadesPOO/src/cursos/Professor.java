package cursos;

public class Professor {
    private String nome;
    private String especialidade;

    public Professor(String nome, String especialidade) {
        this.nome = nome;
        this.especialidade = especialidade;
    }

    // get e set do 2ti
    public String getNome() {
        return nome;
    }

    public String getEspecialidade() {
        return especialidade;
    }
}