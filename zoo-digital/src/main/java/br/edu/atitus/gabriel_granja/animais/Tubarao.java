package br.edu.atitus.gabriel_granja.animais;

import br.edu.atitus.gabriel_granja.comportamentos.Nado;
import br.edu.atitus.gabriel_granja.comportamentos.Predacao;
import br.edu.atitus.gabriel_granja.especies.Peixe;

public class Tubarao extends Peixe implements Nado, Predacao {

    public Tubarao(String nome, int idade) {
        super(nome, idade, "Tubarão-branco (Carcharodon carcharias)", "salgada");
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " não emite sons — aproxima-se da presa em silêncio total.");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " tritura a presa com fileiras de dentes regeneráveis.");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " nada continuamente para manter oxigênio nas guelras.");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " detecta sinais elétricos e sangue a quilômetros de distância.");
    }
}
