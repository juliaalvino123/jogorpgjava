package sistema;

import personagens.Jogador;
import entidades.Entidade;

import java.util.Scanner;

public class Combate {

    Scanner entrada = new Scanner(System.in);

    public void iniciarCombate(Jogador jogador, Entidade entidade) {

        int opcao;

        System.out.println("\n===== COMBATE INICIADO =====");

        do {

            System.out.println("\n1 - Atacar");
            System.out.println("2 - Defender");
            System.out.println("3 - Fugir");

            opcao = entrada.nextInt();

            switch (opcao) {

                case 1:

                    jogador.atacar();

                    entidade.receberDano(jogador.getDano());

                    System.out.println("Vida do inimigo: " + entidade.getVida());

                    if (entidade.getVida() > 0) {

                        entidade.atacar();

                        jogador.receberDano(entidade.getDanoMental());

                        System.out.println("Sua vida: " + jogador.getVida());
                    }

                    break;

                case 2:

                    jogador.defender();
                    break;

                case 3:

                    System.out.println("Você fugiu.");
                    return;

                default:

                    System.out.println("Opção inválida.");
            }

        } while (jogador.getVida() > 0 && entidade.getVida() > 0);

        if (jogador.getVida() <= 0) {

            System.out.println("\nVocê morreu.");

        } else {

            System.out.println("\nEntidade derrotada!");
        }
    }
}