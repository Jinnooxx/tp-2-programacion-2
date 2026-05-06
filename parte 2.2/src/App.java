
import java.util.List;
import java.util.LinkedList;


public class App {
    public static void main(String[] args) throws Exception {
        List<String> listaInmutable = List.of("A", "B", "C");

        System.out.println("Lista inmutable: " + listaInmutable);

        try {
            listaInmutable.add("D");
        } catch (UnsupportedOperationException e) {
            System.out.println("No se puede modificar la lista inmutable.");
        }

        LinkedList<String> listaMutable = new LinkedList<>(listaInmutable);

        listaMutable.add(1, "X");

        System.out.println("Lista mutable (LinkedList):");
        for (String elemento : listaMutable) {
            System.out.println(elemento);
        }
    }
}
