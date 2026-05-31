package br.edu.atitus.gabriel_granja.especies;

/**
 * Classe abstrata que representa o grupo dos Peixes.
 */
public abstract class Peixe extends Animal {

    private String tipoAgua; // "doce", "salgada" ou "ambas"

    public Peixe(String nome, int idade, String especie, String tipoAgua) {
        super(nome, idade, especie);
        this.tipoAgua = tipoAgua;
    }

    public String getTipoAgua() {
        return tipoAgua;
    }

    public void setTipoAgua(String tipoAgua) {
        this.tipoAgua = tipoAgua;
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " (peixe) engole seu alimento na água.");
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Água: %s", tipoAgua);
    }
}
