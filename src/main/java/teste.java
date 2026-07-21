import java.util.Scanner;

public class teste {
    public static void main(String[] args){
//        Primeiro Programa
//        System.out.println("Hello Java World!");

//        Segundo Programa
        Scanner input = new Scanner(System.in);
        System.out.print("Digite o seu nome: ");
        String name = input.nextLine();
        System.out.println("Seja muito bem vindo, " + name + "!");
    }
}
