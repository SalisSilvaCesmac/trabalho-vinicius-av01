package q2;

class NoFila {
    int valor;
    int prioridade;
    NoFila proximo;

    public NoFila(int valor, int prioridade) {
        this.valor = valor;
        this.prioridade = prioridade;
        this.proximo = null;
    }
}

class FilaPrioridade {
    private NoFila inicio;

    public void enqueue(int valor, int prioridade) {
        if (prioridade < 1 || prioridade > 10) {
            System.out.println("Prioridade inválida!");
            return;
        }

        NoFila novo = new NoFila(valor, prioridade);

        if (inicio == null || prioridade > inicio.prioridade) {
            novo.proximo = inicio;
            inicio = novo;
        } else {
            NoFila atual = inicio;
            while (atual.proximo != null &&
                   atual.proximo.prioridade >= prioridade) {
                atual = atual.proximo;
            }
            novo.proximo = atual.proximo;
            atual.proximo = novo;
        }
    }

    public void dequeue() {
        if (inicio == null) {
            System.out.println("Fila vazia!");
            return;
        }
        System.out.println("Removido: " + inicio.valor);
        inicio = inicio.proximo;
    }

    public int count() {
        int contador = 0;
        NoFila atual = inicio;
        while (atual != null) {
            contador++;
            atual = atual.proximo;
        }
        return contador;
    }

    public void display() {
        NoFila atual = inicio;
        while (atual != null) {
            System.out.print(atual.valor + "(" + atual.prioridade + ") ");
            atual = atual.proximo;
        }
        System.out.println();
    }
}