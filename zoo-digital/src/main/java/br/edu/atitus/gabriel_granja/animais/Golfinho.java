package br.edu.atitus.gabriel_granja.animais;

import br.edu.atitus.gabriel_granja.comportamentos.Nado;
import br.edu.atitus.gabriel_granja.comportamentos.Predacao;
import br.edu.atitus.gabriel_granja.especies.Mamifero;

public class Golfinho extends Mamifero implements Nado, Predacao {

    public Golfinho(String nome, int idade) {
        super(nome, idade, "Golfinho (Delphinus delphis)", false);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " emite cliques e assobios para ecolocalização.");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " engole peixes inteiros enquanto nada.");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " nada em alta velocidade e dá saltos acrobáticos.");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " caça peixes em grupo usando técnicas cooperativas.");
    }
}
