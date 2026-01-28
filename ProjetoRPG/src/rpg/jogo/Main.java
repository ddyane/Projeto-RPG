package rpg.jogo;

import java.util.Scanner;

import rpg.personagens.*;
import rpg.combate.SistemaCombate;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== RPG DE COMBATE ===");

        System.out.println("\nEscolha o personagem do Jogador 1:");
        Classe p1 = escolherPersonagem(scanner);

        System.out.println("\nEscolha o personagem do Jogador 2:");
        Classe p2 = escolherPersonagem(scanner);

        System.out.println("\nPersonagens escolhidos:");
        p1.mostrarStatus();
        p2.mostrarStatus();

        SistemaCombate combate = new SistemaCombate(p1, p2);
        combate.iniciarCombate();

        scanner.close();
    }

    private static Classe escolherPersonagem(Scanner scanner) {

        System.out.println("1 - Guerreiro");
        System.out.println("2 - Mago");
        System.out.println("3 - Assassino");
        System.out.println("4 - Curandeiro");

        System.out.print("Opção: ");
        int opcao = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Digite o nome do personagem: ");
        String nome = scanner.nextLine();

        switch (opcao) {
            case 1:
                return new Guerreiro(nome);
            case 2:
                return new Mago(nome);
            case 3:
                return new Assassino(nome);
            case 4:
                return new Curandeiro(nome);
            default:
                System.out.println("Opção inválida. Guerreiro escolhido por padrão.");
                return new Guerreiro(nome);
        }
    }
}