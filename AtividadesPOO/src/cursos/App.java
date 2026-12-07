package cursos;

public class App {
    public static void main(String[] args) {
        
    	Professor professor = new Professor("Dr. Anderson Veiga", "Orientação a Objetos I");

        Livro livro1 = new Livro("Researcher", "Pedro Henrique Rocha de Andrade");
        Livro livro2 = new Livro("Curso LaTeX", "Pedro Henrique Rocha de Andrade");

        Curso curso = new Curso("Engenharia de Computação");

        curso.cadastrarProfessor(professor);
        curso.adicionarModulo("Módulo 1: Introdução a Pesquisa e Escrita Acadêmica", 20);
        curso.adicionarModulo("Módulo 2: O que é LaTeX", 20);
        curso.adicionarModulo("Módulo 3: Compilação e Metadados", 20);
        curso.adicionarLivro(livro1);
        curso.adicionarLivro(livro2);
        curso.exibirEmenta();
    }
}