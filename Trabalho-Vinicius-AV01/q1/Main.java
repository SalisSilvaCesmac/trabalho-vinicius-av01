package q1;

public class Main {
    public static void main(String[] args) {
        q1.FilaSequencial fila = new q1.FilaSequencial();
        fila.enqueue(10);
        fila.enqueue(20);
        fila.enqueue(30);
        fila.display();
        fila.enqueue(40);
        fila.enqueue(50);
        fila.enqueue(60); // Deve mostrar "Fila cheia!"
        fila.expand();
        fila.enqueue(60);
        fila.display();
    }
}
