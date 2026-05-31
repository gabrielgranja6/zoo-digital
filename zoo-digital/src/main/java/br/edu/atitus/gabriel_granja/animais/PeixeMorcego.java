package br.edu.atitus.gabriel_granja.animais;

import br.edu.atitus.gabriel_granja.comportamentos.Nado;
import br.edu.atitus.gabriel_granja.especies.Peixe;

public class PeixeMorcego extends Peixe implements Nado {

    public PeixeMorcego(String nome, int idade) {
        super(nome, idade, "Peixe-morcego (Ogcocephalus darwini)", "salgada");
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " produz sons de baixa frequência para comunicação.");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " atrai presas com o apêndice luminoso na cabeça.");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " 'caminha' pelo fundo do mar usando suas nadadeiras como pernas.");
    }
}
