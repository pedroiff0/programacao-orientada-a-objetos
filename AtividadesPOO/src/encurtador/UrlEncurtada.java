package encurtador;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class UrlEncurtada {
    private String enderecoOriginal;
    private String codigo;
    private int quantidadeAcessos;
    private LocalDateTime dataCriacao;

    public UrlEncurtada(String enderecoOriginal, String codigo) {
        this.enderecoOriginal = enderecoOriginal;
        this.codigo = codigo;
        this.quantidadeAcessos = 0;
        this.dataCriacao = LocalDateTime.now();
    }

    //usar get e set dos metodos? lembro disso do 2ti
    
    public String getEnderecoOriginal() {
        return enderecoOriginal;
    }

    public String getCodigo() {
        return codigo;
    }

    public int getQuantidadeAcessos() {
        return quantidadeAcessos;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void registrarAcesso() {
        this.quantidadeAcessos++;
    }

    public void exibirEstatisticas() {
    	//isso aqui eu pesquisei pra ficar bonito!!
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        System.out.println("Código: [" + codigo + "]");
        System.out.println("URL Original: " + enderecoOriginal);
        System.out.println("Acessos: " + quantidadeAcessos);
        System.out.println("Data de Criação: " + dataCriacao.format(formato));
    }
}