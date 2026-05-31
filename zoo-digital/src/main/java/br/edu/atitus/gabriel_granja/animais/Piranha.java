package br.edu.atitus.gabriel_granja.animais;

import br.edu.atitus.gabriel_granja.comportamentos.Nado;
import br.edu.atitus.gabriel_granja.comportamentos.Predacao;
import br.edu.atitus.gabriel_granja.especies.Peixe;

public class Piranha extends Peixe implements Nado, Predacao {

    public Piranha(String nome, int idade) {
        super(nome, idade, "Piranha (Pygocentrus nattereri)", "doce");
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " range os dentes ameaçadoramente.");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " devora a presa com seus dentes triangulares e afiados.");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " circula em cardume pelas águas turvas da Amazônia.");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " ataca em bando, deixando apenas os ossos da presa.");
    }
}
