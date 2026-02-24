package ex3;

public class Controle 
{
	public void verificarNumeros(int[] vetor) 
	{
        for (int numero : vetor) 
        {
            if (numero % 2 != 0) 
            {
                System.out.println(numero + " é ÍMPAR");
            } 
            else if (numero % 10 == 0) 
            {
                System.out.println(numero + " é PAR e múltiplo de 10");
            }
        }
    }
}
