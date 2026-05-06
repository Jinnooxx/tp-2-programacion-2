

import java.util.HashMap;

public class App {
    public static void main(String[] args) throws Exception {
        HashMap<Integer, String> usuarios = new HashMap<>();

        usuarios.put(1, "Juan");
        usuarios.put(2, "Ana");
        usuarios.put(3, "Pedro");

        String nombre = usuarios.get(2);
        System.out.println("Usuario con ID 2: " + nombre);

        usuarios.replace(2, "María");

        usuarios.remove(3);

        System.out.println("Mapa final:");
        System.out.println(usuarios);    }
}
