
import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
        ArrayList<String> lista = new ArrayList<>();

        lista.add("Juan");
        lista.add("Ana");
        lista.add("Pedro");

        lista.set(1, "María");

        String primero = lista.get(0);
        System.out.println("Primer elemento: " + primero);

        lista.remove(lista.size() - 1);

        // Mostrar lista final
        System.out.println("Lista final:");
        for (String nombre : lista) {
            System.out.println(nombre);
        }
    }
}
