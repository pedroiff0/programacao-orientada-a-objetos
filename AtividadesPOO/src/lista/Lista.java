package lista;

//generics: <T> passando o tipo pois new ArrayList<Pessoa> passsa pessoa como tipo
public class Lista<T> {

    private T[] elementos; 
    private int quantidade; 

    public Lista(int capacidade) {
        if (capacidade <= 0) {
            throw new IllegalArgumentException("Capacidade inválida: " + capacidade);
        }
        T[] ts = (T[]) new Object[capacidade]; // poderia ter iniciado aqui: (T[]) new Object[10];
		this.elementos = ts; // pra compilar e evitar a observação do pdf
        this.quantidade = 0;
    }

    public Lista() {
        this(10); // to iniciando o tamanho minimo em 10 
    }

    private void garantirCapacidade() {
        if (quantidade == elementos.length) {
            int novaCapacidade = elementos.length * 2;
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
}
