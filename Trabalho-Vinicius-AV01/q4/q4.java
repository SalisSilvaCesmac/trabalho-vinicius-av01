package q4;

class NoPilha {
    int valor;
    int prioridade;
    NoPilha proximo;

    public NoPilha(int valor, int prioridade) {
        this.valor = valor;
        this.prioridade = prioridade;
        this.proximo = null;
    }
}

class PilhaMonotonica {
    private NoPilha topo;
    private int count;

    public void push(int valor, int prioridade) {
        if (prioridade < 1 || prioridade > 10) {
            System.out.println("Prioridade inválida!");
            return;
        }

        if (topo != null && prioridade < topo.prioridade) {
            System.out.println("Inserção rejeitada! Quebra da monotonia.");
            return;
        }

        NoPilha novo = new NoPilha(valor, prioridade);
        novo.proximo = topo;
        topo = novo;
        count++;
        System.out.println("Inserido: " + valor);
    }

    public void pop() {
        if (isEmpty()) {
            System.out.println("Pilha vazia!");
            return;
        }
        System.out.println("Removido: " + topo.valor);
        topo = topo.proximo;
        count--;
    }

    public void peek() {
        if (isEmpty()) {
            System.out.println("Pilha vazia!");
            return;
        }
        System.out.println("Topo: " + topo.valor + " | " + topo.prioridade);
    }

    public boolean isEmpty() {
        return topo == null;
    }

    public int count() {
        return count;
    }

    public void display() {
        NoPilha atual = topo;
        while (atual != null) {
            System.out.println(atual.valor + " | " + atual.prioridade);
            atual = atual.proximo;
        }
    }
}
