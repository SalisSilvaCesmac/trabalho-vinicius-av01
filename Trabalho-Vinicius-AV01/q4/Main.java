package q4;

public class Main {
    public static void main(String[] args) {
        PilhaMonotonica pilha = new PilhaMonotonica();

        pilha.push(10, 5);
        pilha.push(20, 6);
        pilha.push(30, 4); // Rejeitado
        pilha.push(40, 7);

        pilha.peek();
        pilha.pop();
        pilha.peek();
        System.out.println("Total de elementos: " + pilha.count());
    }

    
}
 