import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Nome: ");
        String nome = scan.nextLine();

        Banco usuario = new Banco(nome);

        System.out.println();
        System.out.println("Depositar - 1");
        System.out.println("Sacar     - 2");
        System.out.println("Ver Saldo - 3");
        System.out.println("Sair      - 4");

        boolean menu = true;
        while (menu == true) {
            System.out.println();
            System.out.print("> ");
            int command = scan.nextInt();

            if(command == 1) {
                System.out.print("Valor> ");
                double valor = scan.nextDouble();
                usuario.depositar(valor);
            } else if(command == 2) {
                System.out.print("Valor> ");
                double valor = scan.nextDouble();
                usuario.sacar(valor);
            } else if(command == 3) {
                System.out.println(usuario.verSaldo());
            } else if(command == 4) {
                menu = false;
            }
        }
    }
}