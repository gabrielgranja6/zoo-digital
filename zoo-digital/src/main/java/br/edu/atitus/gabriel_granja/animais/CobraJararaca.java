package br.edu.atitus.gabriel_granja.animais;

import br.edu.atitus.gabriel_granja.comportamentos.Predacao;
import br.edu.atitus.gabriel_granja.especies.Reptil;

public class CobraJararaca extends Reptil implements Predacao {

    public CobraJararaca(String nome, int idade) {
        super(nome, idade, "Jararaca (Bothrops jararaca)", true);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " sibila ameaçadoramente: Ssssss!");
    }

    @Override
    public void comer() {
        super.comer();
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " injeta veneno hemotóxico na presa e aguarda sua morte.");
    }
}
