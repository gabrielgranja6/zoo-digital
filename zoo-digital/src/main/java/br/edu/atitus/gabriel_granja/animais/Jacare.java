package br.edu.atitus.gabriel_granja.animais;

import br.edu.atitus.gabriel_granja.comportamentos.Nado;
import br.edu.atitus.gabriel_granja.comportamentos.Predacao;
import br.edu.atitus.gabriel_granja.especies.Reptil;

public class Jacare extends Reptil implements Nado, Predacao {

    public Jacare(String nome, int idade) {
        super(nome, idade, "Jacaré (Caiman latirostris)", false);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " emite um rosnado grave e ameaçador.");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " gira violentamente para despedaçar sua presa.");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " nada com movimentos ondulatórios da cauda, quase imóvel.");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " fica imóvel na margem esperando a presa se aproximar.");
    }
}
