package Desafio2;

public abstract class Heroi {

    private String nome;
    private String poder;

    public Heroi(String nome, String poder)
    {
        this.nome = nome;
        this.poder = poder;
    }
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getPoder() {
        return poder;
    }

    public void setPoder(String poder) {
        this.poder = poder;
    }

    public abstract void Atacar();
}
