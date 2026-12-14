package lista;

public class Principal {

    public static void main(String[] args) {
        Lista<String> nomes = new Lista<>();
        System.out.println("isEmpty antes de inserir: " + nomes.isEmpty());

        nomes.add("Ana");
        nomes.add("Bia");
        nomes.add("Caio");
        nomes.add(1, "Davi");

        System.out.println("size: " + nomes.size());
        for (int i = 0; i < nomes.size(); i++) {
            System.out.println(i + ": " + nomes.get(i));
        }

        System.out.println("get(2): " + nomes.get(2));
        System.out.println("indexOf(Caio): " + nomes.indexOf("Caio"));
        System.out.println("contains(Zeca): " + nomes.contains("Zeca"));
        System.out.println("set(0, Eva) devolveu: " + nomes.set(0, "Eva"));
        System.out.println("remove(Bia): " + nomes.remove("Bia"));
        System.out.println("remove(Zeca): " + nomes.remove("Zeca"));
        System.out.println("remove(0): " + nomes.remove(0));
        System.out.println("isEmpty depois: " + nomes.isEmpty());

        // comeca com capacidade 10 e dobra sozinha: 10, 20, 40
        Lista<Integer> numeros = new Lista<>();
        for (int i = 0; i < 25; i++) {
            numeros.add(i * i);
        }
        System.out.println("inteiros: " + numeros.size() + ", ultimo: " + numeros.get(numeros.size() - 1));

        try {
            nomes.add(-1, "x");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("add(-1): " + e.getMessage());
        }

        try {
            nomes.add(99, "x");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("add(99): " + e.getMessage());
        }

        try {
            nomes.get(-1);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("get(-1): " + e.getMessage());
        }

        try {
            nomes.get(nomes.size());
        } catch (IndexOutOfBoundsException e) {
            System.out.println("get(size): " + e.getMessage());
        }

        try {
            nomes.remove(10);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("remove(10): " + e.getMessage());
        }

        try {
            nomes.set(10, "x");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("set(10): " + e.getMessage());
        }

        try {
            new Lista<String>(0);
        } catch (IllegalArgumentException e) {
            System.out.println("new Lista(0): " + e.getMessage());
        }
    }
}
