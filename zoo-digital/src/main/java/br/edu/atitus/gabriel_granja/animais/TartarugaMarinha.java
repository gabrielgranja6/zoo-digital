package br.edu.atitus.gabriel_granja.animais;

import br.edu.atitus.gabriel_granja.comportamentos.Nado;
import br.edu.atitus.gabriel_granja.especies.Reptil;

public class TartarugaMarinha extends Reptil implements Nado {

    public TartarugaMarinha(String nome, int idade) {
        super(nome, idade, "Tartaruga-marinha (Chelonia mydas)", false);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " não emite sons — permanece em silêncio nas profundezas.");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " come algas marinhas e medusas com o bico córneo.");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " nada elegantemente usando as nadadeiras dianteiras como asas.");
    }
}
