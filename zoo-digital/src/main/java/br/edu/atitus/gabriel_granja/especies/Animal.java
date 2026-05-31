package br.edu.atitus.gabriel_granja.especies;

import org.apache.commons.lang3.StringUtils;

/**
 * Classe abstrata base para todos os animais do zoo digital.
 */
public abstract class Animal {

    // Atributo estático que conta o total de animais cadastrados
    private static int contador = 0;

    // Atributos de instância encapsulados
    private String nome;
    private int idade;
    private String especie;

    // Construtor
    public Animal(String nome, int idade, String especie) {
        this.nome = StringUtils.capitalize(nome.trim());
        this.idade = idade;
        this.especie = especie;
        contador++;
    }

    // Método abstrato — cada animal emite seu próprio som
    public abstract void emitirSom();

    // Método comer() sem parâmetro — pode ser sobrescrito pelos subgrupos
    public void comer() {
        System.out.println(nome + " está comendo.");
    }

    // Sobrecarga: comer(String alimento) — declarado como final, não pode ser sobrescrito
    public final void comer(String alimento) {
        System.out.println(nome + " está comendo " + alimento + ".");
    }

    // Método estático para obter o total de animais
    public static int getContador() {
        return contador;
    }

    // Método estático para resetar o contador (útil em testes)
    public static void resetarContador() {
        contador = 0;
    }

    // Getters e Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = StringUtils.capitalize(nome.trim());
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getEspecie() {
        return especie;
    }

    protected void setEspecie(String especie) {
        this.especie = especie;
    }

    @Override
    public String toString() {
        return String.format("Nome: %-15s | Idade: %2d ano(s) | Espécie: %s",
                nome, idade, especie);
    }
}
