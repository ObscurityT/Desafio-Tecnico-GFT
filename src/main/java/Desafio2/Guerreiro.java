package Desafio2;

public class Guerreiro extends Heroi {

    public Guerreiro(String nome, String poder)
    {
        super(nome, poder);
    }

    @Override
    public void Atacar()
    {
        System.out.println(getPoder());
    }
}
