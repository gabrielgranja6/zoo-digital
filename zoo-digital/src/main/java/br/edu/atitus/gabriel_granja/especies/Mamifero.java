package br.edu.atitus.gabriel_granja.especies;

/**
 * Classe abstrata que representa o grupo dos Mamíferos.
 */
public abstract class Mamifero extends Animal {

    private boolean pelagem;

    public Mamifero(String nome, int idade, String especie, boolean pelagem) {
        super(nome, idade, especie);
        this.pelagem = pelagem;
    }

    public boolean isPelagem() {
        return pelagem;
    }

    public void setPelagem(boolean pelagem) {
        this.pelagem = pelagem;
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " (mamífero) mastiga seu alimento com cuidado.");
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Pelagem: %s", pelagem ? "Sim" : "Não");
    }
}
