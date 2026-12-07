package lista;

public class Principal {

    public static void main(String[] args) {
        Lista<String> nomes = new Lista<>(2);
        nomes.add("Ana");
        nomes.add("Bia");
        nomes.add("Caio");
        nomes.add(1, "Davi");
        System.out.println("Lista: " + nomes + " (size=" + nomes.size() + ")");
        System.out.println("get(2): " + nomes.get(2));
        System.out.println("indexOf(Caio): " + nomes.indexOf("Caio"));
        System.out.println("contains(Zeca): " + nomes.contains("Zeca"));
        System.out.println("set(0, Eva) devolveu: " + nomes.set(0, "Eva"));
        System.out.println("remove(Bia): " + nomes.remove("Bia"));
        System.out.println("remove(Zeca): " + nomes.remove("Zeca"));
        System.out.println("remove(0): " + nomes.remove(0));
        System.out.println("Lista: " + nomes + " isEmpty=" + nomes.isEmpty());

        Lista<Integer> numeros = new Lista<>();
        for (int i = 0; i < 25; i++) {
            numeros.add(i * i);
        }
        System.out.println("Inteiros: " + numeros);

        testar(() -> nomes.add(-1, "x"), "add(-1)");
        testar(() -> nomes.add(99, "x"), "add(99)");
        testar(() -> nomes.get(-1), "get(-1)");
        testar(() -> nomes.get(nomes.size()), "get(size)");
        testar(() -> nomes.remove(10), "remove(10)");
        testar(() -> nomes.set(10, "x"), "set(10)");
        testar(() -> new Lista<String>(0), "new Lista(0)");
        testar(() -> new Lista<String>(-5), "new Lista(-5)");
    }

    private static void testar(Runnable acao, String descricao) {
        try {
            acao.run();
            System.out.println(descricao + ": sem exceção (inesperado)");
        } catch (IndexOutOfBoundsException | IllegalArgumentException e) {
            System.out.println(descricao + ": " + e.getClass().getSimpleName() + " - " + e.getMessage());
        }
    }
}
