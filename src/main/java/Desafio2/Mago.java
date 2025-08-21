package Desafio2;

public class Mago  extends Heroi {
    public Mago(String nome, String poder)
    {
        super(nome,poder);
    }

    @Override
    public void Atacar()
    {
        System.out.println(getPoder());
    }
}
