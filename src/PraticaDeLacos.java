import java.util.Scanner;

public class PraticaDeLacos {
    public static void main(String[] args) {
        int opcao = 0;
        do {
            tabuada();
            do {

                System.out.println("Digite 1 se deseja sair ou continuar 2");
                System.out.println("Opção 1: Continuar");
                System.out.println("Opção 2: Sair");
                Scanner scanner = new Scanner(System.in);
                opcao = scanner.nextInt();
                if (opcao == 1){
                    System.out.println("Escreva uma palavra ou uma frase");
                    scanner.nextLine();
                    String frase = scanner.nextLine();

                    System.out.println("Você digitou: ");
                    System.out.println(frase);
                    break;
                } else if (opcao == 2){
                    System.out.println("Obrigado por utilizar o nosso sistema, espero que tenha gostado.");
                }

            } while (opcao != 2);
        }while (opcao != 2);

    }
    public static void tabuada(){
        System.out.println("Informe o número que vc queira saber a tabuada");
        Scanner scanner = new Scanner(System.in);
        int numero = scanner.nextInt();
        int i = 1;
        while ( i <=10){
            System.out.println(i+" X "+numero+" = "+i*numero);
            ++i;
        }

    }
}
