package br.edu.atitus.gabriel_granja.animais;

import br.edu.atitus.gabriel_granja.comportamentos.Nado;
import br.edu.atitus.gabriel_granja.comportamentos.Voo;
import br.edu.atitus.gabriel_granja.especies.Ave;

public class Pato extends Ave implements Voo, Nado {

    public Pato(String nome, int idade) {
        super(nome, idade, "Pato (Anas platyrhynchos)", 0.9);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " faz: Quack quack!");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " filtra alimento na água com seu bico chato.");
    }

    @Override
    public void voar() {
        System.out.println(getNome() + " levanta voo batendo as asas rapidamente.");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " nada na superfície da água com graça.");
    }
}
