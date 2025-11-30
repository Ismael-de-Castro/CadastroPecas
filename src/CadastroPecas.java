import java.util.Scanner;

public class CadastroPecas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] aprovados = new int[10];
        int[] ajustes = new int[10];
        int[] sucatas = new int[10];
        int countAprov = 0, countAjus = 0, countSuca = 0;

        for (int i = 0; i < 10; i++) {
            int id = lerInt(scanner, "Digite o ID da peça #" + (i + 1) + ": ", 1, Integer.MAX_VALUE);
            int qtd = lerInt(scanner, "Digite a quantidade (0 a 100): ", 0, 100);
            int acao = lerInt(scanner, "Ação (1 - Aprovar, 2 - Ajustar, 3 - Sucatar): ", 1, 3);

            if (acao == 1) aprovados[countAprov++] = id;
            else if (acao == 2) ajustes[countAjus++] = id;
            else sucatas[countSuca++] = id;

            System.out.println("Peça cadastrada!\n");
        }

        System.out.println("\n--- PEÇAS CADASTRADAS ---");
        mostrar("Aprovadas", aprovados, countAprov);
        mostrar("Para Ajuste", ajustes, countAjus);
        mostrar("Sucatadas", sucatas, countSuca);

        scanner.close();
    }

    // Método para ler e validar entrada inteira dentro de um intervalo
    public static int lerInt(Scanner scanner, String msg, int min, int max) {
        int valor;
        while (true) {
            System.out.print(msg);
            if (scanner.hasNextInt()) {
                valor = scanner.nextInt();
                if (valor >= min && valor <= max) return valor;
            } else {
                scanner.next(); // limpar entrada inválida
            }
            System.out.println("Entrada inválida. Tente novamente.");
        }
    }

    // Método para mostrar os IDs de uma categoria
    public static void mostrar(String titulo, int[] vetor, int count) {
        System.out.print(titulo + ": ");
        for (int i = 0; i < count; i++) {
            System.out.print(vetor[i] + " ");
        }
        System.out.println();
    }
}
