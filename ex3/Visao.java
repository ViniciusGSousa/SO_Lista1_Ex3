package ex3;

import java.util.Scanner;
import ex3.Controle;

public class Visao 
{
	public static void main(String[] args) 
	{
        Scanner sc = new Scanner(System.in);
        Controle controle = new Controle();

        System.out.print("Digite o tamanho do vetor (máximo 100): ");
        int n = sc.nextInt();

        if (n > 100) 
        {
            System.out.println("Tamanho inválido! Máximo permitido é 100.");
            sc.close();
            return;
        }

        int[] vetor = new int[n];

        for (int i = 0; i < n; i++) 
        {
            System.out.print("Digite o valor da posição " + i + ": ");
            vetor[i] = sc.nextInt();
        }

        System.out.println("\nResultado:");

        controle.verificarNumeros(vetor);

        sc.close();
    }
}
