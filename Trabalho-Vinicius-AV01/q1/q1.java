package q1;

class FilaSequencial {
    private int[] fila;
    private int inicio;
    private int fim;
    private int tamanho;

    public FilaSequencial() {
        fila = new int[5];
        inicio = 0;
        fim = 0;
        tamanho = 0;
    }

    public void enqueue(int valor) {
        if (tamanho == fila.length) {
            System.out.println("Fila cheia!");
            return;
        }
        fila[fim] = valor;
        fim++;
        tamanho++;
    }

    public void dequeue() {
        if (tamanho == 0) {
            System.out.println("Fila vazia!");
            return;
        }
        System.out.println("Removido: " + fila[inicio]);
        inicio++;
        tamanho--;
    }

    public void expand() {
        int[] novaFila = new int[fila.length * 2];
        for (int i = 0; i < tamanho; i++) {
            novaFila[i] = fila[inicio + i];
        }
        fila = novaFila;
        inicio = 0;
        fim = tamanho;
        System.out.println("Fila expandida para tamanho " + fila.length);
    }

    public void display() {
        for (int i = inicio; i < fim; i++) {
            System.out.print(fila[i] + " ");
        }
        System.out.println();
    }
}