package br.edu.atitus.gabriel_granja.animais;

import br.edu.atitus.gabriel_granja.comportamentos.Predacao;
import br.edu.atitus.gabriel_granja.comportamentos.Voo;
import br.edu.atitus.gabriel_granja.especies.Ave;

public class Aguia extends Ave implements Voo, Predacao {

    public Aguia(String nome, int idade) {
        super(nome, idade, "Águia (Aquila chrysaetos)", 2.2);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " solta um grito agudo e poderoso: Kriiiii!");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " rasga sua presa com o bico curvo e afiado.");
    }

    @Override
    public void voar() {
        System.out.println(getNome() + " plana em grandes círculos a grande altitude.");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " mergulha em picada a 150 km/h sobre sua presa.");
    }
}
