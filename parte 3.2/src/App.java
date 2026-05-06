
import java.util.ArrayDeque;

public class App {
    public static void main(String[] args) throws Exception {

        ArrayDeque<String> deque = new ArrayDeque<>();

        deque.addFirst("A");
        deque.addLast("B");
        deque.addFirst("C");
        deque.addLast("D");

        System.out.println("Deque actual: " + deque);

        String primero = deque.removeFirst();
        String ultimo = deque.removeLast();

        System.out.println("Elemento removido del inicio: " + primero);
        System.out.println("Elemento removido del final: " + ultimo);

        System.out.println("Deque final: " + deque);
    }
}
