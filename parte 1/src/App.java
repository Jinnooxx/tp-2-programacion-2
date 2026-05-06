public class App {
    public static void main(String[] args) throws Exception {
        int[] numeros = new int[5];

        numeros[0] = 10;
        numeros[1] = 20;
        numeros[2] = 30;
        numeros[3] = 40;
        numeros[4] = 50;
        

        numeros[2] = 99;

        int ultimo = numeros[numeros.length - 1];

        System.out.println("Tercer elemento actualizado: " + numeros[2]);
        System.out.println("Último elemento: " + ultimo);


    }
}
