package introducao;

class Carro {
    String fabricante;
    String modelo;
    int anoFabricacao;
    double velocidade;

    void acelerar(){
        velocidade += 10;
        System.out.println("Acelerando..." + velocidade);
    }
    
    void frear() {
        velocidade -= 10;
        System.out.println("Freando..." + velocidade);
    }
}
