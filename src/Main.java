import personagens.*;
import entidades.*;
import sistema.*;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite o nome do seu agente:");

        String nome = entrada.nextLine();

        System.out.println("\nBem-vindo, agente " + nome + ".");

        System.out.println("\nA Ordem do Véu é uma organização responsável");
        System.out.println("por investigar eventos paranormais e impedir");
        System.out.println("que entidades ameacem o mundo real.");

        System.out.println("\nSua primeira missão foi iniciada.");

        System.out.println("Relatórios indicam atividades estranhas");
        System.out.println("em um hospital abandonado nos arredores da cidade.");

        System.out.println("\nSeu objetivo é investigar o local,");
        System.out.println("coletar pistas e sobreviver.");

        System.out.println("\nPressione ENTER para continuar...");
        entrada.nextLine();


        System.out.println("\nEscolha sua classe:");
        System.out.println("1 - Combatente");
        System.out.println("2 - Especialista");
        System.out.println("3 - Ocultista");

        int escolha = entrada.nextInt();

        Jogador jogador;

        switch (escolha) {

            case 1:
                jogador = new Combatente(nome);
                break;

            case 2:
                jogador = new Especialista(nome);
                break;

            case 3:
                jogador = new Ocultista(nome);
                break;

            default:
                System.out.println("Classe inválida.");
                return;
        }

        System.out.println("\nAgente criado com sucesso!");

        jogador.mostrarStatus();

        Demonio inimigo = new Demonio();

        Combate combate = new Combate();

        combate.iniciarCombate(jogador, inimigo);

        entrada.close();
    }
}