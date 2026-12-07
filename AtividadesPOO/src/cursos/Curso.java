package cursos;

import java.util.ArrayList;
import java.util.List;

public class Curso {
    private String nome;
    private Professor professorResponsavel;

    private List<Modulo> modulos;
    private List<Livro> livros;

    public Curso(String nome) {
        this.nome = nome;
        this.modulos = new ArrayList<>();
        this.livros = new ArrayList<>();
    }

    public void cadastrarProfessor(Professor professor) {
        this.professorResponsavel = professor;
    }

    public void adicionarModulo(String titulo, int cargaHoraria) {
        Modulo novoModulo = new Modulo(titulo, cargaHoraria);
        this.modulos.add(novoModulo);
    }

    public void adicionarLivro(Livro livro) {
        this.livros.add(livro);
    }

    public int calcularCargaHorariaTotal() {
        int soma = 0;
        for (Modulo m : modulos) {
            soma += m.getCargaHoraria();
        }
        return soma;
    }

    public void exibirEmenta() {
        System.out.println("==================================================");
        System.out.println("             EMENTA DO CURSO: " + this.nome        );
        System.out.println("==================================================");
        
        // aqui eu fiz o if else por puro costume
        if (professorResponsavel != null) {
            System.out.println("Professor: " + professorResponsavel.getNome() 
                + " (Especialidade: " + professorResponsavel.getEspecialidade() + ")");
        } else {
            System.out.println("Professor: Não definido");
        }
        
        System.out.println("Carga Horária Total: " + calcularCargaHorariaTotal() + " horas");
        
        System.out.println("\n--- Grade de Módulos ---");
        if (modulos.isEmpty()) {
            System.out.println("Nenhum módulo adicionado.");
        } else {
            for (Modulo m : modulos) {
                System.out.println("• " + m.getTitulo() + " - " + m.getCargaHoraria() + "h");
            }
        }
        
        System.out.println("\n--- Bibliografia Recomendada ---");
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
        } else {
            for (Livro l : livros) {
                System.out.println("• " + l.getTitulo() + " (Autor: " + l.getAutor() + ")");
            }
        }
        System.out.println("==================================================\n");
    }
}