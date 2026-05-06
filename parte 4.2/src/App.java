
import java.util.TreeMap;
import java.util.Set;

public class App {
    public static void main(String[] args) throws Exception {
        TreeMap<Integer, String> usuarios = new TreeMap<>();

        usuarios.put(3, "Pedro");
        usuarios.put(1, "Juan");
        usuarios.put(2, "Ana");

        Set<Integer> claves = usuarios.keySet();

        System.out.println("Usuarios ordenados por ID:");

        for (Integer clave : claves) {
            System.out.println("ID: " + clave + " → Nombre: " + usuarios.get(clave));
        }
    }
}
