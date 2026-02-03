package tarefa;

import java.util.Scanner;

public class AtividadeRepeticao {
    public static void main(String[] args) {
        //Variaveis da classe principal
        int num1;
        Scanner sc = new Scanner(System.in);

        //Mensagem perguntado ao usuario qual ordem ele quer ver se é crescente ou descrecente
        System.out.println("Digite um número para decidir qual ordem você quer ver, 1 - para crescente e 2 - para descrecente: ");
        num1 = sc.nextInt();

        //Estrutura condicional para verificar qual ordem quer ver
        switch(num1) {

            //Caso escolha 1 ele puxara a função numCrescente
            case 1:
                     numCrescente();
                break;

                //Caso escolha 2 puxara a função numDescrecente
            case 2:
                    numDescrecente();
                break;
                //Estrutura separa para verificar se recebeu um valor valido e se não ele mostar a mensagem e retorna para o inicio do programa
            default:
                    System.out.println("Digite um numero valído");
                    main(args);
                break;
        }

    }

    public static void numCrescente() {
        //Variaveis da função numCrescente
        String nome;
        int num2, cont;
        Scanner sc = new Scanner(System.in);

        //Mensagem para mostrar ao usuario que deve digitar seu nome
        System.out.println("Digite seu nome para fazer a repeticão dele para teste, se tiver mais de 6 letras: ");
        nome = sc.nextLine();

        //Variavel cont vai receber o numero de letras do nome do usuario
        cont = nome.length();

        //Mensagem perguntando qual numero deseja ver a ordem
        System.out.println("Digite o numero que deseja ver a ordem crescente: ");
        num2 = sc.nextInt();

        //Logica condicional que verifica se o numero de letrar do usuario é menor que 6 ou maior-igual a 6
        if(cont < 6) {
            System.out.println("A ordem da forma crescente é: ");

            //Estrutura de repetição que vai fazer a contagem de forma crescente até o numero desejado
            for (int x = 0; x <= num2; x++) {
                System.out.println(x);
            }
            System.out.println("Está é a contagem");
        }
        else if(cont >= 6){

            System.out.println("A ordem da forma crescente é: ");

            //Estrutura de repetição que vai fazer a contagem de forma crescente até o numero desejado e que vai mostrar o nome do usuario e a quantidade de letras no nome
            for(int i = 0; i <= num2; i++) {
                System.out.println("A ordem é: " + i + " e seu nome: " + nome + " a quantidade de letras no nome: " + cont);
            }
        }
    }

    public static void numDescrecente() {
        //Variaveis da função numDescrecente
        int num3, cont;
        String nome;
        Scanner sc = new Scanner(System.in);

        //Mensagem para mostrar ao usuario que deve digitar seu nome
        System.out.println("Digite seu nome para fazer a repeticão dele para teste, se tiver mais de 6 letras: ");
        nome = sc.nextLine();

        //Variavel cont vai receber o numero de letras do nome do usuario
        cont = nome.length();

        //Mensagem perguntando qual numero deseja ver a ordem
        System.out.println("Digite o numero que deseja ver a ordem descrecente: ");
        num3 = sc.nextInt();

        System.out.println("A ordem da forma descrecente é: ");

        //Logica condicional que verifica se o numero de letrar do usuario é menor que 6 ou maior-igual a 6
     if(cont < 6) {

         //Estrutura de repetição que vai fazer a contagem de forma descrecente até 0
        for (int y = 0; y <= num3; num3--) {
            System.out.println(num3);
        }
        System.out.println("Esta é a contagem");
    }
     else if(cont >= 6){

         //Estrutura de repetição que vai fazer a contagem de forma descrecente até 0 e que vai mostrar o nome do usuario e a quantidade de letras no nome
         for(int k = 0; k <= num3; num3--){
             System.out.println("A ordem é: " + num3 + " e seu nome: " + nome + " a quantidade de letras no nome: " + cont);
         }
     }
    }
}
