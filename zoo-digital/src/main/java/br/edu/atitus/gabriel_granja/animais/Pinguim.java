package br.edu.atitus.gabriel_granja.animais;

import br.edu.atitus.gabriel_granja.comportamentos.Nado;
import br.edu.atitus.gabriel_granja.comportamentos.Predacao;
import br.edu.atitus.gabriel_granja.especies.Ave;

public class Pinguim extends Ave implements Nado, Predacao {

    public Pinguim(String nome, int idade) {
        super(nome, idade, "Pinguim (Spheniscus magellanicus)", 0.7);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " grasna alto: Graaa graaa!");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " engole peixes frescos inteiros.");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " nada como um torpedo, usando as asas como nadadeiras.");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " está caçando krill no gelo.");
    }
}
