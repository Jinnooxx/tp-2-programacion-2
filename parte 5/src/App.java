
import java.util.ArrayList;
import java.util.Collections;

public class App {
    public static void main(String[] args) throws Exception {
        ArrayList<Empleado> lista = new ArrayList<>();

        lista.add(new Empleado("Juan", 30));
        lista.add(new Empleado("Ana", 25));
        lista.add(new Empleado("Pedro", 35));

        // Ordenar por edad (orden natural)
        Collections.sort(lista, new EmpleadoPorNombre());

        System.out.println("Ordenados por edad:");
        for (Empleado e : lista) {
            System.out.println(e);
        }
    }
}
