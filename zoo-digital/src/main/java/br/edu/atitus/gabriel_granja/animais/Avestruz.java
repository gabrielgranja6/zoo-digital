package br.edu.atitus.gabriel_granja.animais;

import br.edu.atitus.gabriel_granja.comportamentos.Corrida;
import br.edu.atitus.gabriel_granja.especies.Ave;

public class Avestruz extends Ave implements Corrida {

    public Avestruz(String nome, int idade) {
        super(nome, idade, "Avestruz (Struthio camelus)", 2.0);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " emite um rugido grave e estrondoso.");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " come plantas, sementes e insetos do chão.");
    }

    @Override
    public void correr() {
        System.out.println(getNome() + " corre a até 70 km/h — o animal bípede mais veloz do mundo!");
    }
}
