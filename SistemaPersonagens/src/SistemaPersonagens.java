

import java.util.Scanner;
import java.util.ArrayList;

public class SistemaPersonagens {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        ArrayList<Personagem> personagens =
                new ArrayList<>();

        Guerreiro guerreiro =
                new Guerreiro("Thor", 10, 100, 50);

        Mago mago =
                new Mago("Merlin", 8, 80, 200);

        Arqueiro arqueiro =
                new Arqueiro("Legolas", 9, 90, 95);

        personagens.add(guerreiro);
        personagens.add(mago);
        personagens.add(arqueiro);

        int opcao;

        do {

            System.out.println("===== MENU =====");
            System.out.println("1 - Mostrar personagens");
            System.out.println("2 - Atacar");
            System.out.println("0 - Sair");

            System.out.print("Escolha: ");

            opcao = entrada.nextInt();

            switch(opcao) {

                case 1:

                    for (Personagem p : personagens) {

                        p.mostrarStatus();

                        System.out.println();
                    }

                    break;

                case 2:

                    for (Personagem p : personagens) {

                        p.atacar();
                    }

                    break;

                case 0:

                    System.out.println("Programa encerrado.");

                    break;

                default:

                    System.out.println("Opção inválida!");
            }

        } while(opcao != 0);

        entrada.close();
    }
}
        // TODO code application