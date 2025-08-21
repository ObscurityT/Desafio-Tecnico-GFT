package Desafio1;

import java.util.Scanner;

public class DetectorPalindromo {


    public static void CheckPalindromo(String frase)
    {
        int left = 0;
        int right = frase.length() - 1;

        while(left < right)
        {
            if(frase.charAt(left) != frase.charAt(right))
            {
                System.out.println("Não é um palindromo!");
                return;
            }
            left++;
            right--;
        }
        System.out.println("É um palíndromo!");
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Por favor digite a frase: ");
        String texto = scanner.nextLine().toLowerCase();
        String fraseNoSpace = texto.replaceAll("\\s", "");

        CheckPalindromo(fraseNoSpace);
    }
}

