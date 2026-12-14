package lista.teste;

import lista.Lista;

public class TesteObjetos {

    public static void main(String[] args) {
        Lista<Pessoa> pessoas = new Lista<>();
        Pessoa ana = new Pessoa("Ana", "111");
        pessoas.add(ana);
        pessoas.add(new Pessoa("Bia", "222"));

        for (int i = 0; i < pessoas.size(); i++) {
            System.out.println(i + ": " + pessoas.get(i).getNome() + " - " + pessoas.get(i).getCpf());
        }

        // outro objeto, mesmo CPF: a lista encontra porque usa equals
        Pessoa outraAna = new Pessoa("Ana Maria", "111");
        System.out.println("contains(outraAna): " + pessoas.contains(outraAna));
        System.out.println("indexOf(outraAna): " + pessoas.indexOf(outraAna));
        System.out.println("remove(outraAna): " + pessoas.remove(outraAna));
        System.out.println("size: " + pessoas.size());

        // lista do tipo da interface: aceita qualquer classe que a implemente
        Lista<Alertavel> alertas = new Lista<>();
        alertas.add(new Email());
        alertas.add(new SMS());

        for (int i = 0; i < alertas.size(); i++) {
            alertas.get(i).enviar("Sistema fora do ar!");
        }
    }
}
