import java.util.Arrays;
import java.util.Random;

public class Exercicio07 {
    public static void main(String[] args) {
        Random random = new Random();
        int ordem = random.nextInt(1, 7);
        int[][] matriz = new int[ordem][ordem];

        //gerar e imprimir a matriz
        System.out.println("\nValores originais");
        for (int i = 0; i < matriz.length; i++){
            for (int j = 0; j < matriz.length; j++){
                matriz[i][j] = random.nextInt(3, 20);
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }

        //trocar os elementos

        //imprimir a matriz
        System.out.println("\nImpressão após a troca dos elementos");
        for (int i = 0; i < matriz.length; i++){
            for (int j = 0; j < matriz.length; j++){
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
