package introducao;

public class Lampada {
    boolean estado;
    String cor;

    void acender() {
        estado = true;
        System.out.println("Lâmpada ligada");
    }
    
    void apagar() {
        estado = false;
        System.out.println("Lâmpada desligada");
    }
    
    void alternar() {
        estado = !estado;
        if (estado) {
            System.out.println("Lâmpada apagada");
        } else {
            System.out.println("Lâmpada ligada");
        }
    }

    void imprimir() {
        System.out.println("Estado: " + estado);
    }
}
