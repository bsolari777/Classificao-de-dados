import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static int carregarDicionario(Trie trie, String caminho)
            throws IOException {

        int quantidade = 0;

        try (BufferedReader arquivo =
                     new BufferedReader(new FileReader(caminho))) {

            String palavra;

            while ((palavra = arquivo.readLine()) != null) {
                if (trie.inserir(palavra)) {
                    quantidade++;
                }
            }
        }

        return quantidade;
    }

    public static void main(String[] args) {

        Trie trie = new Trie();
        Scanner scanner = new Scanner(System.in);

        try {
            int total = carregarDicionario(trie, "dados/words.txt");
            System.out.println(total + " palavras carregadas.");

        } catch (IOException e) {
            System.out.println("Erro ao carregar o dicionario: "
                    + e.getMessage());
        }

        String opcao;

        do {
            System.out.println("\n1 - Buscar palavra");
            System.out.println("2 - Autocomplete");
            System.out.println("3 - Cadastrar palavra");
            System.out.println("0 - Sair");
            System.out.print("Opcao: ");

            opcao = scanner.nextLine();

            switch (opcao) {

                case "1":
                    System.out.print("Palavra: ");

                    if (trie.buscar(scanner.nextLine())) {
                        System.out.println("Palavra encontrada.");
                    } else {
                        System.out.println("Palavra nao encontrada.");
                    }
                    break;

                case "2":
                    System.out.print("Prefixo: ");
                    trie.autocomplete(scanner.nextLine());
                    break;

                case "3":
                    System.out.print("Nova palavra: ");

                    if (trie.inserir(scanner.nextLine())) {
                        System.out.println("Palavra cadastrada.");
                    } else {
                        System.out.println("Palavra invalida ou ja cadastrada.");
                    }
                    break;

                case "0":
                    System.out.println("Encerrando programa.");
                    break;

                default:
                    System.out.println("Opcao invalida.");
            }

        } while (!opcao.equals("0"));

        scanner.close();
    }
}