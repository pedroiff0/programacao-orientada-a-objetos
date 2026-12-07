package cursos;

public class Modulo {
    private String titulo;
    private int cargaHoraria;

    public Modulo(String titulo, int cargaHoraria) {
        this.titulo = titulo;
        this.cargaHoraria = cargaHoraria;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }
}