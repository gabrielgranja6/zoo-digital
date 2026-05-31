package br.edu.atitus.gabriel_granja.animais;

import br.edu.atitus.gabriel_granja.comportamentos.Corrida;
import br.edu.atitus.gabriel_granja.comportamentos.Nado;
import br.edu.atitus.gabriel_granja.comportamentos.Predacao;
import br.edu.atitus.gabriel_granja.especies.Mamifero;

public class Cachorro extends Mamifero implements Corrida, Nado, Predacao {

    private String raca;

    public Cachorro(String nome, int idade, String raca) {
        super(nome, idade, "Cachorro (Canis lupus familiaris)", true);
        this.raca = raca;
    }

    public String getRaca() {
        return raca;
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " faz: Au au! Au au!");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " devora sua ração com entusiasmo.");
    }

    @Override
    public void correr() {
        System.out.println(getNome() + " corre abanando o rabo.");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " nada usando o estilo 'cachorrinho'.");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " está caçando a meia que roubou.");
    }

    @Override
    public String toString() {
        return super.toString() + " | Raça: " + raca;
    }
}
