import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int quantidade = 0;

        // Solicita a quantidade de carros (máximo 50)
        do {
            System.out.print("Quantos carros deseja cadastrar? (máximo 50): ");
            quantidade = scanner.nextInt();
            scanner.nextLine(); // limpa o buffer

            if (quantidade < 1 || quantidade > 50) {
                System.out.println("Quantidade inválida! Informe um valor entre 1 e 50.");
            }
        } while (quantidade < 1 || quantidade > 50);

        // Cria o vetor de Carros com o tamanho definido pelo usuário
        Carro[] carros = new Carro[quantidade];

        // Preenche cada objeto Carro
        for (int i = 0; i < quantidade; i++) {
            System.out.println("\n--- Cadastro do Carro " + (i + 1) + " ---");

            System.out.print("Nome do carro: ");
            String nome = scanner.nextLine();

            System.out.print("Marca: ");
            String marca = scanner.nextLine();

            System.out.print("Ano: ");
            int ano = scanner.nextInt();

            System.out.print("Preço (R$): ");
            double preco = scanner.nextDouble();
            scanner.nextLine(); // limpa o buffer

            carros[i] = new Carro(nome, marca, ano, preco);
        }

        // Exibe os resultados
        System.out.println("\n========================================");
        System.out.println("         LISTA DE CARROS CADASTRADOS    ");
        System.out.println("========================================");

        double somaPrecos = 0;

        for (int i = 0; i < carros.length; i++) {
            System.out.println((i + 1) + ". " + carros[i].nome +
                    " | " + carros[i].marca +
                    " | Ano: " + carros[i].ano +
                    " | R$ " + String.format("%.2f", carros[i].preco));
            somaPrecos += carros[i].preco;
        }

        System.out.println("----------------------------------------");
        System.out.println("Total de carros cadastrados : " + carros.length);
        System.out.printf("Soma total dos preços       : R$ %.2f%n", somaPrecos);
        System.out.println("========================================");

        scanner.close();
    }
}
