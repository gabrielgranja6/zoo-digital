package br.edu.atitus.gabriel_granja.animais;

import br.edu.atitus.gabriel_granja.comportamentos.Corrida;
import br.edu.atitus.gabriel_granja.comportamentos.Escalada;
import br.edu.atitus.gabriel_granja.comportamentos.Nado;
import br.edu.atitus.gabriel_granja.especies.Reptil;

public class Iguana extends Reptil implements Corrida, Escalada, Nado {

    public Iguana(String nome, int idade) {
        super(nome, idade, "Iguana (Iguana iguana)", false);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " bufa e golpeia a cauda quando ameaçada.");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " mastiga folhas e frutas com calma.");
    }

    @Override
    public void correr() {
        System.out.println(getNome() + " corre rapidamente em terreno plano para escapar de predadores.");
    }

    @Override
    public void escalar() {
        System.out.println(getNome() + " sobe em árvores usando garras afiadas com facilidade.");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " mergulha e nada em rios para escapar de predadores.");
    }
}
