public class TrieNode {

    TrieNode[] filhos;
    boolean fimPalavra;

    public TrieNode() {
        filhos = new TrieNode[26];
        fimPalavra = false;
    }
}