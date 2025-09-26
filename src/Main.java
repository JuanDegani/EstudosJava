import java.util.Scanner;

public class Main {
    public static void main (String[] args) {

        System.out.print("Digite o seu nome: ");
        Scanner leitor = new Scanner(System.in);
        String nomeUsuario = leitor.nextLine();
        System.out.println("Olá, " + nomeUsuario + "!");
        System.out.println("Tudo bem?");
    }


}

