package br.edu.atitus.gabriel_granja.especies;

/**
 * Classe abstrata que representa o grupo dos Répteis.
 */
public abstract class Reptil extends Animal {

    private boolean venenoso;

    public Reptil(String nome, int idade, String especie, boolean venenoso) {
        super(nome, idade, especie);
        this.venenoso = venenoso;
    }

    public boolean isVenenoso() {
        return venenoso;
    }

    public void setVenenoso(boolean venenoso) {
        this.venenoso = venenoso;
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " (réptil) engole sua presa inteira.");
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Venenoso: %s", venenoso ? "Sim" : "Não");
    }
}
