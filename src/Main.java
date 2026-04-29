public class Main {
    public static void main(String[] args) {


        int[] numeros = {10, 5, 30, 2, 18, 7};

        Maiormenor mm = new Maiormenor(numeros);


        mm.encontrarMaiormenor();


        System.out.println("Maior valor: " + mm.getMaior());
        System.out.println("Menor valor: " + mm.getMenor());
    }
}