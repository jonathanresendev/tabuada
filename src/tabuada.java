import java.util.Scanner;

public class tabuada {

    public static void main(String[] args){

        Scanner scan = new Scanner(System.in);

        System.out.println("Olá! Hoje vamos estudar a tabuada!");

        calculaTabuada(scan);

        scan.close();

    }

    public static void calculaTabuada(Scanner scan){

        int numCalcula, num, numTabuada;
        String menu, mensagem;
        String opcao1 = "Continuar", opcao2 = "Sair";

        do {
            System.out.println("Digite um número e mostrarei a tabuada dele: ");
            num = scan.nextInt();
            scan.nextLine();

            numTabuada = 0;

            while (numTabuada <= 10){

                numCalcula = num * numTabuada;
                System.out.println(num + " x " + numTabuada + " = " + numCalcula);
                numTabuada++;
            }

            while (true){

                System.out.println("Deseja permanecer estudando a tabuada?");
                System.out.println("Opção 1: Continuar\nOpção 2: Sair\n");
                System.out.println("Digite a opção que deseja: ");
                menu = scan.nextLine();

                if (menu.equalsIgnoreCase(opcao1) || menu.equalsIgnoreCase(opcao2)){
                    break;
                }else {
                    System.out.println("Opção inválida, digite 'continuar' ou 'sair'!\n");
                }
            }

            if(menu.equalsIgnoreCase(opcao2)){
                System.out.println("Obrigado por utilizar o nosso sistema, espero que tenha gostado.");
            }else if (menu.equalsIgnoreCase(opcao1)){
                System.out.println("Escreva uma palavra ou frase: ");
                mensagem = scan.nextLine();
                System.out.println("Sua mensagem foi:\n" + mensagem + "\nAgora vamos continuar estudando!\n");
            }

        }while (menu.equalsIgnoreCase(opcao1));

    }

}
