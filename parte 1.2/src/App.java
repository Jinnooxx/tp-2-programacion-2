import java.util.Arrays;

public class App {
    public static void main(String[] args) throws Exception {

        String[] nombres = {"Lucas", "Ana", "Pedro", "Sofía", "Juan"};

        Arrays.sort(nombres);

        System.out.println("Arreglo ordenado:");
        for (String nombre : nombres) {
            System.out.println(nombre);
        }

        String buscado = "Pedro";
        int posicion = Arrays.binarySearch(nombres, buscado);

        if (posicion >= 0) {
            System.out.println("El nombre '" + buscado + "' está en la posición: " + posicion);
        } else {
            System.out.println("El nombre no fue encontrado.");
        }
    }
}
