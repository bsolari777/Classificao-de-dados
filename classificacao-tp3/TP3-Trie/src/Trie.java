import java.util.Locale;

public class Trie {

    private TrieNode raiz;

    public Trie() {
        raiz = new TrieNode();
    }

    private String normalizar(String palavra) {
        return palavra.trim().toLowerCase(Locale.ROOT);
    }

    private boolean validar(String palavra) {
        return palavra.matches("[a-z]+");
    }

    public boolean inserir(String palavra) {
        palavra = normalizar(palavra);

        if (!validar(palavra)) {
            return false;
        }

        TrieNode atual = raiz;

        for (int i = 0; i < palavra.length(); i++) {
            int indice = palavra.charAt(i) - 'a';

            if (atual.filhos[indice] == null) {
                atual.filhos[indice] = new TrieNode();
            }

            atual = atual.filhos[indice];
        }

        if (atual.fimPalavra) {
            return false;
        }

        atual.fimPalavra = true;
        return true;
    }

    public boolean buscar(String palavra) {
        palavra = normalizar(palavra);

        if (!validar(palavra)) {
            return false;
        }

        TrieNode atual = raiz;

        for (int i = 0; i < palavra.length(); i++) {
            int indice = palavra.charAt(i) - 'a';

            if (atual.filhos[indice] == null) {
                return false;
            }

            atual = atual.filhos[indice];
        }

        return atual.fimPalavra;
    }

    public void autocomplete(String prefixo) {
        prefixo = normalizar(prefixo);

        if (!validar(prefixo)) {
            System.out.println("Prefixo invalido.");
            return;
        }

        TrieNode atual = raiz;

        for (int i = 0; i < prefixo.length(); i++) {
            int indice = prefixo.charAt(i) - 'a';

            if (atual.filhos[indice] == null) {
                System.out.println("Nenhuma sugestao encontrada.");
                return;
            }

            atual = atual.filhos[indice];
        }

        listarPalavras(atual, prefixo, 10);
    }

    private int listarPalavras(TrieNode atual, String palavra, int limite) {

        if (atual.fimPalavra) {
            System.out.println(palavra);
            limite--;
        }

        for (int i = 0; i < 26 && limite > 0; i++) {
            if (atual.filhos[i] != null) {
                char letra = (char) ('a' + i);

                limite = listarPalavras(atual.filhos[i],
                        palavra + letra, limite);
            }
        }

        return limite;
    }
}