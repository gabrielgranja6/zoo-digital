package br.edu.atitus.gabriel_granja.animais;

import br.edu.atitus.gabriel_granja.comportamentos.Corrida;
import br.edu.atitus.gabriel_granja.comportamentos.Predacao;
import br.edu.atitus.gabriel_granja.especies.Mamifero;

public class Lobo extends Mamifero implements Corrida, Predacao {

    private int tamanhoMatilha;

    public Lobo(String nome, int idade, int tamanhoMatilha) {
        super(nome, idade, "Lobo (Canis lupus)", true);
        this.tamanhoMatilha = tamanhoMatilha;
    }

    public int getTamanhoMatilha() {
        return tamanhoMatilha;
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " uiva para a lua: Auuuuuu!");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " divide a presa com sua matilha de " + tamanhoMatilha + " membros.");
    }

    @Override
    public void correr() {
        System.out.println(getNome() + " corre em bando perseguindo sua presa.");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " coordena a caçada da matilha estrategicamente.");
    }

    @Override
    public String toString() {
        return super.toString() + " | Matilha: " + tamanhoMatilha + " membros";
    }
}
