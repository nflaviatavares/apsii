package exercicio03;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Livro livro = new Livro();
        CD cd = new CD();

        // Entrada dos dados do Livro
        System.out.println("=== Cadastro de Livro ===");
        System.out.print("Digite o nome do livro: ");
        livro.setNome(scanner.nextLine());

        System.out.print("Digite o preço do livro: ");
        livro.setPreco(Double.parseDouble(scanner.nextLine()));

        System.out.print("Digite o autor do livro: ");
        livro.setAutor(scanner.nextLine());

        // Entrada dos dados do CD
        System.out.println("\n=== Cadastro de CD ===");
        System.out.print("Digite o nome do CD: ");
        cd.setNome(scanner.nextLine());

        System.out.print("Digite o preço do CD: ");
        cd.setPreco(Double.parseDouble(scanner.nextLine()));

        System.out.print("Digite o número de faixas do CD: ");
        cd.setNumFaixas(Integer.parseInt(scanner.nextLine()));

        // Exibindo as informações do CD cadastrado
        cd.exibeInformacoes();

        scanner.close();
    }
}
