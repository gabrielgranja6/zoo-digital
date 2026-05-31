package br.edu.atitus.gabriel_granja.especies;

/**
 * Classe abstrata que representa o grupo das Aves.
 */
public abstract class Ave extends Animal {

    private double envergadura; // em metros

    public Ave(String nome, int idade, String especie, double envergadura) {
        super(nome, idade, especie);
        this.envergadura = envergadura;
    }

    public double getEnvergadura() {
        return envergadura;
    }

    public void setEnvergadura(double envergadura) {
        this.envergadura = envergadura;
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " (ave) bica seu alimento.");
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Envergadura: %.1f m", envergadura);
    }
}
