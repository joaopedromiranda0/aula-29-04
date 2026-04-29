public class Maiormenor {

    private int[] numeros;
    private int maior;
    private int menor;

    public Maiormenor(int[] numeros) {
        this.numeros = numeros;
    }


    public void encontrarMaiormenor() {
        if (numeros == null || numeros.length == 0) {
            System.out.println("Array vazio!");
            return;
        }

        maior = numeros[0];
        menor = numeros[0];

        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > maior) {
                maior = numeros[i];
            }
            if (numeros[i] < menor) {
                menor = numeros[i];
            }
        }
    }


    public int getMaior() {
        return maior;
    }

    public int getMenor() {
        return menor;
    }
}