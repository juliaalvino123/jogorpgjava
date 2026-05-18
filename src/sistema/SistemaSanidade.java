package sistema;

import personagens.Jogador;

public class SistemaSanidade {

    public void reduzirSanidade(Jogador jogador, int valor) {

        jogador.setSanidade(jogador.getSanidade() - valor);

        if (jogador.getSanidade() < 50) {
            System.out.println("Você começa a ouvir vozes...");
        }

        if (jogador.getSanidade() <= 0) {
            System.out.println("Você enlouqueceu.");
        }
    }
    }