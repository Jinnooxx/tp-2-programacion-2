import java.util.HashSet;


public class App {
    public static void main(String[] args) throws Exception {

        HashSet<Integer> conjunto = new HashSet<>();

        conjunto.add(10);
        conjunto.add(10);
        conjunto.add(10);

        System.out.println("Tamaño del conjunto: " + conjunto.size());

        if (conjunto.contains(10)) {
            System.out.println("El número 10 existe en el conjunto.");
        }

        conjunto.remove(10);

        System.out.println("Conjunto después de eliminar:");
        System.out.println(conjunto);
    
    }
}
