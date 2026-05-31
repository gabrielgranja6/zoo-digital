package br.edu.atitus.gabriel_granja.animais;

import br.edu.atitus.gabriel_granja.comportamentos.Nado;
import br.edu.atitus.gabriel_granja.comportamentos.Predacao;
import br.edu.atitus.gabriel_granja.especies.Peixe;

public class Traira extends Peixe implements Nado, Predacao {

    public Traira(String nome, int idade) {
        super(nome, idade, "Traíra (Hoplias malabaricus)", "doce");
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " não emite sons audíveis — permanece em silêncio absoluto.");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " ataca de surpresa e devora a presa com dentes afiados.");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " nada em rios e lagoas de água doce, próximo à margem.");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " fica imóvel nas pedras e ataca peixes menores de emboscada.");
    }
}
