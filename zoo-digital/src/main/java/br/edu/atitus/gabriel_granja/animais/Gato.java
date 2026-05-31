package br.edu.atitus.gabriel_granja.animais;

import br.edu.atitus.gabriel_granja.comportamentos.Corrida;
import br.edu.atitus.gabriel_granja.comportamentos.Escalada;
import br.edu.atitus.gabriel_granja.comportamentos.Predacao;
import br.edu.atitus.gabriel_granja.especies.Mamifero;

public class Gato extends Mamifero implements Corrida, Predacao, Escalada {

    public Gato(String nome, int idade) {
        super(nome, idade, "Gato (Felis catus)", true);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " faz: Miau... miau!");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " come sua ração com indiferença total.");
    }

    @Override
    public void correr() {
        System.out.println(getNome() + " corre em zigue-zague atrás de um fio.");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " está caçando um pássaro no jardim.");
    }

    @Override
    public void escalar() {
        System.out.println(getNome() + " sobe na árvore com agilidade felina.");
    }
}
