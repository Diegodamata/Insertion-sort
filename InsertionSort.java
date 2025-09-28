import java.util.Scanner;

public class InsertionSort{
    public static void main(String[] args){

        //Ordenação de dados Insertion-sort

        //Logica: Insiro o meu elemento na posição correta, mantendo a parte esquerda
        //do vetor ordenado e insira o proximo elemento na posição correta da parte esquerda

        Scanner sc = new Scanner(System.in);

        int[] vetor = {10, 7, 5, 3, 1};

        System.out.println("Vetor desordenado: ");
        for (int i : vetor) {
            System.out.print(" " + i);
        }
        
        int aux, j =0;
        for(int i=0; i<vetor.length-1; i++){

            if(vetor[i] > vetor[i+1]){
                aux = vetor[i+1];
                vetor[i+1] = vetor[i];
                vetor[i] = aux;
                j = i - 1;

                while (j>=0) {
                    if(aux<vetor[j]){
                        vetor[j+1] = vetor[j];
                        vetor[j] = aux;
                    }
                    j--;
                }
            }
            
        }

        System.out.println();
        System.out.println("Vetor ordenado com insertion-sort:");
        for (int i : vetor) {
            System.out.print(" " + i);
        }

        sc.close();
    }
}