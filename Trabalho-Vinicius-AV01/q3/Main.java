package q3;

public class Main {
    public static void main(String[] args) {
        PilhaSequencial pilha = new PilhaSequencial();
        
        pilha.push(10);
        pilha.push(20);
        pilha.push(30);
        pilha.push(40);
        pilha.push(50);
        System.out.println("Topo da pilha: " + pilha.peek());
        System.out.println("Elemento removido: " + pilha.pop());
        System.out.println("Topo da pilha após remoção: " + pilha.peek());
        pilha.push(60);
        System.out.println("Topo da pilha: " + pilha.peek());
    }
}