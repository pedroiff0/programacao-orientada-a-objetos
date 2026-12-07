package encurtador;

public class App {
    public static void main(String[] args) {
        GerenciadorUrl sistema = new GerenciadorUrl();

        String cod1 = sistema.cadastrarUrl("https://ge.globo.com/futebol/times/flamengo");
        String cod2 = sistema.cadastrarUrl("https://www.phrandrade.com/");
        String cod3 = sistema.cadastrarUrl("https://research.phrandrade.com");
        
        
        System.out.println("Código 1 gerado: " + cod1);
        System.out.println("Código 2 gerado: " + cod2);
        System.out.println("Código 3 gerado: " + cod3);

        
        System.out.println("Endereço correspondente a " + cod1 + ": " + sistema.consultarUrl(cod1));
        System.out.println("Endereço correspondente a " + cod2 + ": " + sistema.consultarUrl(cod2));
        System.out.println("Endereço correspondente a " + cod3 + ": " + sistema.consultarUrl(cod3));

        
        sistema.consultarUrl(cod1); // acessar printando 
        sistema.consultarUrl(cod1); // acessar printando
        System.out.println("URL [https://encurtador.com.br/" + cod1 + "] + 2x");      

        sistema.consultarUrl("XXXX"); // codigo maluco (mostrar o erro)

        sistema.cadastrarUrl(""); // link vazio (mostrar o erro)

        sistema.exibirHistorico();
    }
}