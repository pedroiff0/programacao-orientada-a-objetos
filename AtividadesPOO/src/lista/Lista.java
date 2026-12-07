package lista;

public class Lista<T> {

    private T[] elementos;
    private int quantidade;

    @SuppressWarnings("unchecked")
    public Lista(int capacidade) {
        if (capacidade <= 0) {
            throw new IllegalArgumentException("Capacidade inválida: " + capacidade);
        }
        this.elementos = (T[]) new Object[capacidade];
        this.quantidade = 0;
    }

    public Lista() {
        this(10);
    }

    private void garantirCapacidade() {
        if (quantidade == elementos.length) {
            int novaCapacidade = Math.max(elementos.length + 1, elementos.length + elementos.length / 2);
            elementos = java.util.Arrays.copyOf(elementos, novaCapacidade);
        }
    }

    private void validarIndiceConsulta(int index) {
        if (index < 0 || index >= quantidade) {
            throw new IndexOutOfBoundsException("Índice inválido: " + index + ", tamanho: " + quantidade);
        }
    }

    public void add(T element) {
        garantirCapacidade();
        elementos[quantidade++] = element;
    }

    public void add(int index, T element) {
        if (index < 0 || index > quantidade) {
            throw new IndexOutOfBoundsException("Índice inválido: " + index + ", tamanho: " + quantidade);
        }
        garantirCapacidade();
        for (int i = quantidade; i > index; i--) {
            elementos[i] = elementos[i - 1];
        }
        elementos[index] = element;
        quantidade++;
    }

    public boolean remove(T element) {
        int index = indexOf(element);
        if (index == -1) {
            return false;
        }
        return remove(index);
    }

    public boolean remove(int index) {
        validarIndiceConsulta(index);
        for (int i = index; i < quantidade - 1; i++) {
            elementos[i] = elementos[i + 1];
        }
        elementos[--quantidade] = null;
        return true;
    }

    public T get(int index) {
        validarIndiceConsulta(index);
        return elementos[index];
    }

    public int indexOf(T element) {
        for (int i = 0; i < quantidade; i++) {
            if (element == null ? elementos[i] == null : element.equals(elementos[i])) {
                return i;
            }
        }
        return -1;
    }

    public int size() {
        return quantidade;
    }

    public boolean isEmpty() {
        return quantidade == 0;
    }

    public boolean contains(T element) {
        return indexOf(element) != -1;
    }

    public T set(int index, T element) {
        validarIndiceConsulta(index);
        T anterior = elementos[index];
        elementos[index] = element;
        return anterior;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < quantidade; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(elementos[i]);
        }
        return sb.append("]").toString();
    }
}
