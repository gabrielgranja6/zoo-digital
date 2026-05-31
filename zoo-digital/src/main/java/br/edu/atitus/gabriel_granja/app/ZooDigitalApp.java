package br.edu.atitus.gabriel_granja.app;

import br.edu.atitus.gabriel_granja.animais.*;
import br.edu.atitus.gabriel_granja.comportamentos.Corrida;
import br.edu.atitus.gabriel_granja.comportamentos.Nado;
import br.edu.atitus.gabriel_granja.comportamentos.Predacao;
import br.edu.atitus.gabriel_granja.comportamentos.Voo;
import br.edu.atitus.gabriel_granja.especies.Animal;
import org.apache.commons.lang3.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 Classe principal da aplicação Zoo Digital.
 */
public class ZooDigitalApp {

    // Lista de animais durante toda a execução do programa
    private static final List<Animal> animais = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║           BEM-VINDO AO ZOO DIGITAL           ║");
        System.out.println("╚══════════════════════════════════════════════╝");

        int opcao;
        do {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opção: ");
            System.out.println();

            switch (opcao) {
                case 1 -> cadastrarAnimal();
                case 2 -> listarTodosAnimais();
                case 3 -> listarCorredores();
                case 4 -> listarNadadores();
                case 5 -> listarVoadores();
                case 6 -> listarPredadores();
                case 7 -> exibirTotalAnimais();
                case 0 -> System.out.println("Encerrando o Zoo Digital. Até logo!");
                default -> System.out.println("⚠ Opção inválida! Tente novamente.\n");
            }
        } while (opcao != 0);

        scanner.close();
    }

    // ─────────────────────────────────────────────
    //  MENU
    // ─────────────────────────────────────────────

    private static void exibirMenu() {
        System.out.println("┌──────────────────────────────────────────────┐");
        System.out.println("│                    MENU                      │");
        System.out.println("├──────────────────────────────────────────────┤");
        System.out.println("│  1 - Cadastrar Animal                        │");
        System.out.println("│  2 - Listar Todos os Animais                 │");
        System.out.println("│  3 - Listar Animais Corredores               │");
        System.out.println("│  4 - Listar Animais Nadadores                │");
        System.out.println("│  5 - Listar Animais Voadores                 │");
        System.out.println("│  6 - Listar Animais Predadores               │");
        System.out.println("│  7 - Exibir Total de Animais Cadastrados     │");
        System.out.println("│  0 - Sair                                    │");
        System.out.println("└──────────────────────────────────────────────┘");
    }

    // ─────────────────────────────────────────────
    //  OPÇÃO 1 — CADASTRAR ANIMAL
    // ─────────────────────────────────────────────

    private static void cadastrarAnimal() {
        System.out.println("═══ CADASTRAR ANIMAL ═══");
        System.out.println("Escolha o tipo de animal:");
        System.out.println("  [MAMÍFEROS]");
        System.out.println("   1 - Cachorro");
        System.out.println("   2 - Gato");
        System.out.println("   3 - Golfinho");
        System.out.println("   4 - Lobo");
        System.out.println("   5 - Morcego");
        System.out.println("  [AVES]");
        System.out.println("   6 - Pato");
        System.out.println("   7 - Pinguim");
        System.out.println("   8 - Águia");
        System.out.println("   9 - Avestruz");
        System.out.println("  [PEIXES]");
        System.out.println("  10 - Peixe-morcego");
        System.out.println("  11 - Traíra");
        System.out.println("  12 - Piranha");
        System.out.println("  13 - Tubarão");
        System.out.println("  [RÉPTEIS]");
        System.out.println("  14 - Jacaré");
        System.out.println("  15 - Cobra Jararaca");
        System.out.println("  16 - Iguana");
        System.out.println("  17 - Tartaruga Marinha");

        int tipo = lerInteiro("Tipo: ");
        if (tipo < 1 || tipo > 17) {
            System.out.println("⚠ Tipo inválido!\n");
            return;
        }

        String nome = lerString("Nome do animal: ");
        int idade = lerInteiroPositivo("Idade (anos): ");

        // Upcasting — todos armazenados como Animal
        Animal animal = instanciarAnimal(tipo, nome, idade);

        if (animal != null) {
            animais.add(animal);
            System.out.println("✔ Animal cadastrado com sucesso!");
            System.out.println("  → " + animal);
        }
        System.out.println();
    }

    private static Animal instanciarAnimal(int tipo, String nome, int idade) {
        return switch (tipo) {
            case 1 -> {
                String raca = lerString("Raça do cachorro: ");
                yield new Cachorro(nome, idade, raca);
            }
            case 2  -> new Gato(nome, idade);
            case 3  -> new Golfinho(nome, idade);
            case 4 -> {
                int matilha = lerInteiroPositivo("Tamanho da matilha: ");
                yield new Lobo(nome, idade, matilha);
            }
            case 5  -> new Morcego(nome, idade);
            case 6  -> new Pato(nome, idade);
            case 7  -> new Pinguim(nome, idade);
            case 8  -> new Aguia(nome, idade);
            case 9  -> new Avestruz(nome, idade);
            case 10 -> new PeixeMorcego(nome, idade);
            case 11 -> new Traira(nome, idade);
            case 12 -> new Piranha(nome, idade);
            case 13 -> new Tubarao(nome, idade);
            case 14 -> new Jacare(nome, idade);
            case 15 -> new CobraJararaca(nome, idade);
            case 16 -> new Iguana(nome, idade);
            case 17 -> new TartarugaMarinha(nome, idade);
            default -> null;
        };
    }

    // ─────────────────────────────────────────────
    //  OPÇÃO 2 — LISTAR TODOS OS ANIMAIS
    // ─────────────────────────────────────────────

    private static void listarTodosAnimais() {
        System.out.println("═══ TODOS OS ANIMAIS ═══");
        if (animais.isEmpty()) {
            System.out.println("Nenhum animal cadastrado ainda, cadastre um animal válido primeiro..\n");
            return;
        }

        for (int i = 0; i < animais.size(); i++) {
            Animal a = animais.get(i);
            System.out.println("\n[" + (i + 1) + "] " + a);
            System.out.print("    Som:    ");
            a.emitirSom();
            System.out.print("    Comer:  ");
            a.comer();
        }
        System.out.println();
    }

    // ─────────────────────────────────────────────
    //  OPÇÃO 3 — LISTAR CORREDORES
    // ─────────────────────────────────────────────

    private static void listarCorredores() {
        System.out.println("═══ ANIMAIS CORREDORES ═══");
        boolean encontrou = false;

        for (Animal a : animais) {
            if (a instanceof Corrida corredor) {
                System.out.println("\n→ " + a);
                System.out.print("  Corrida: ");
                corredor.correr();
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhum animal corredor cadastrado.");
        }
        System.out.println();
    }

    // ─────────────────────────────────────────────
    //  OPÇÃO 4 — LISTAR NADADORES
    // ─────────────────────────────────────────────

    private static void listarNadadores() {
        System.out.println("═══ ANIMAIS NADADORES ═══");
        boolean encontrou = false;

        for (Animal a : animais) {
            if (a instanceof Nado nadador) {
                System.out.println("\n→ " + a);
                System.out.print("  Nado:    ");
                nadador.nadar();
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhum animal nadador cadastrado.");
        }
        System.out.println();
    }

    // ─────────────────────────────────────────────
    //  OPÇÃO 5 — LISTAR VOADORES
    // ─────────────────────────────────────────────

    private static void listarVoadores() {
        System.out.println("═══ ANIMAIS VOADORES ═══");
        boolean encontrou = false;

        for (Animal a : animais) {
            if (a instanceof Voo voador) {
                System.out.println("\n→ " + a);
                System.out.print("  Voo:     ");
                voador.voar();
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhum animal voador cadastrado.");
        }
        System.out.println();
    }

    // ─────────────────────────────────────────────
    //  OPÇÃO 6 — LISTAR PREDADORES
    // ─────────────────────────────────────────────

    private static void listarPredadores() {
        System.out.println("═══ ANIMAIS PREDADORES ═══");
        boolean encontrou = false;

        for (Animal a : animais) {
            if (a instanceof Predacao predador) {
                System.out.println("\n→ " + a);
                System.out.print("  Caça:    ");
                predador.cacar();
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhum animal predador cadastrado.");
        }
        System.out.println();
    }

    // ─────────────────────────────────────────────
    //  OPÇÃO 7 — TOTAL DE ANIMAIS (atributo static)
    // ─────────────────────────────────────────────

    private static void exibirTotalAnimais() {
        System.out.println("═══ TOTAL DE ANIMAIS ═══");
        System.out.println("Total de animais cadastrados no Zoo Digital: "
                + Animal.getContador());
        System.out.println();
    }

    // ─────────────────────────────────────────────
    //  UTILITÁRIOS DE LEITURA
    // ─────────────────────────────────────────────

    private static int lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim();
            if (StringUtils.isNumeric(entrada)) {
                return Integer.parseInt(entrada);
            }
            System.out.println("⚠ Entrada inválida! Digite um número inteiro.");
        }
    }

    private static int lerInteiroPositivo(String mensagem) {
        while (true) {
            int valor = lerInteiro(mensagem);
            if (valor >= 0) return valor;
            System.out.println("⚠ O valor deve ser maior ou igual a zero.");
        }
    }

    private static String lerString(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim();
            if (StringUtils.isNotBlank(entrada)) return entrada;
            System.out.println("⚠ O campo não pode estar vazio.");
        }
    }
}
