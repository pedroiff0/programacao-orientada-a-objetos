package encurtador;

import java.util.HashMap;
import java.util.Map;

public class GerenciadorUrl {
    private Map<String, UrlEncurtada> urls;
    private GeradorCodigo geradorCodigo;

    public GerenciadorUrl() {
        this.urls = new HashMap<>();
        this.geradorCodigo = new GeradorCodigo();
    }

    public String cadastrarUrl(String enderecoOriginal) {
    	// url vazia
        if (enderecoOriginal == null || enderecoOriginal.trim().isEmpty()) {
            System.out.println("[ERRO] URL não pode ser vazia!");
            return null;
        }

        String urlLimpa = enderecoOriginal.trim();

        // exigir protocolo http e https
        if (!urlLimpa.startsWith("http://") && !urlLimpa.startsWith("https://")) {
            System.out.println("[ERRO] Endereço inválido: \"" + urlLimpa + "\". Deve começar com http:// ou https://");
            return null;
        }

        
       
        String codigo;
        do {
            codigo = geradorCodigo.gerarCodigo();
        } while (urls.containsKey(codigo));

        UrlEncurtada novaUrl = new UrlEncurtada(urlLimpa, codigo);
        urls.put(codigo, novaUrl);
        return codigo;
    }

    
    public String consultarUrl(String codigo) {
    	// tratar erro de vazio ao consultar
        if (!urls.containsKey(codigo)) {
            System.out.println("[AVISO] O código [" + codigo + "] não foi encontrado!");
            return null;
        }

        UrlEncurtada urlEncontrada = urls.get(codigo);
        urlEncontrada.registrarAcesso(); // incrementa a quantidade de usos do link
        System.out.println("https://encurtador.com.br/"+codigo);	
        return urlEncontrada.getEnderecoOriginal();
    }

    // historico
    public void exibirHistorico() {
        System.out.println("==================================================");
        System.out.println("            HISTÓRICO DE URLS ENCURTADAS          ");
        System.out.println("==================================================");
        if (urls.isEmpty()) {
            System.out.println("Nenhuma URL cadastrada.");
        } else {
            // urls.values() pega todos os objetos guardados no Map
            for (UrlEncurtada url : urls.values()) {
                url.exibirEstatisticas();
                System.out.println("--------------------------------------------------");
            }
        }
        System.out.println("==================================================\n");
    }
}