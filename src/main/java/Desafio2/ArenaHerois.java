package Desafio2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class ArenaHerois {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<Heroi> herois = new ArrayList<>();

        herois.add(new Arqueiro("Arqueiro", "Ataca chuva de flechas"));
        herois.add(new Guerreiro("Guerreiro", "Ataca com espada envenenada!"));
        herois.add(new Mago("Mago", "Lança bola de fogo!"));

        System.out.println("Escolha seus heróis! ");
        for(int i = 0; i < herois.size(); i++)
        {
            System.out.println((i + 1) + " - " + herois.get(i).getNome());
        }

        String escolha = scanner.nextLine();
        String escolhas[] = escolha.split(" ");

        int escolha1 = Integer.parseInt(escolhas[0]) - 1;
        int escolha2 = Integer.parseInt(escolhas[1]) - 1;

        Heroi heroi1 = herois.get(escolha1);
        Heroi heroi2 = herois.get(escolha2);


        System.out.println("Herois escolhidos: " + heroi1.getNome() + " vs " + heroi2.getNome());

        heroi1.Atacar();
        heroi2.Atacar();

    }
}
