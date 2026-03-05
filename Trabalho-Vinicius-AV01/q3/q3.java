package q3;

class PilhaSequencial {
    private int[] pilha;
    private int topo;

    public PilhaSequencial() {
        pilha = new int[5];
        topo = -1;
    }

    public void push(int valor) {
        if (topo == pilha.length - 1) {
            expand();
        }
        pilha[++topo] = valor;
    }

    public int pop() {
        if (isEmpty()) {
            System.out.println("Pilha vazia!");
            return -1;
        }
        return pilha[topo--];
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("Pilha vazia!");
            return -1;
        }
        return pilha[topo];
    }

    public boolean isEmpty() {
        return topo == -1;
    }

    private void expand() {
        int[] nova = new int[pilha.length * 2];
        for (int i = 0; i < pilha.length; i++) {
            nova[i] = pilha[i];
        }
        pilha = nova;
        System.out.println("Pilha expandida para " + pilha.length);
    }
}