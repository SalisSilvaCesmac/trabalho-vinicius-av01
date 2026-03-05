package q2;

public class Main {
    public static void main(String[] args) {
        FilaPrioridade fila = new FilaPrioridade();
        
        fila.enqueue(10, 5);
        fila.enqueue(20, 3);
        fila.enqueue(30, 8);
        fila.enqueue(40, 1);
        fila.enqueue(60, 9);


        System.out.println("Fila de Prioridade:");
        fila.display();

        System.out.println("Contagem de elementos: " + fila.count());

        fila.dequeue();
        System.out.println("Após remover o elemento de maior prioridade:");
        fila.display();
    }
}