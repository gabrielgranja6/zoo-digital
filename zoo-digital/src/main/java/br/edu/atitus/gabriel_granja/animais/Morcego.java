package br.edu.atitus.gabriel_granja.animais;

import br.edu.atitus.gabriel_granja.comportamentos.Predacao;
import br.edu.atitus.gabriel_granja.comportamentos.Voo;
import br.edu.atitus.gabriel_granja.especies.Mamifero;

public class Morcego extends Mamifero implements Voo, Predacao {

    public Morcego(String nome, int idade) {
        super(nome, idade, "Morcego (Chiroptera)", false);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " emite ultrassons para navegação: chi chi chi!");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " come insetos capturados em pleno voo.");
    }

    @Override
    public void voar() {
        System.out.println(getNome() + " voa silenciosamente na escuridão da noite.");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " caça insetos usando ecolocalização precisa.");
    }
}
