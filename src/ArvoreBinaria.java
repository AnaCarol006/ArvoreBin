public class ArvoreBinaria {

    private No raiz;

    public ArvoreBinaria() {
        this.raiz = null;
    }

    // Método para inserir valores
    public void inserir(int valor) {
        raiz = inserirRecursivo(raiz, valor);
    }

    private No inserirRecursivo(No atual, int valor) {

        if (atual == null) {
            return new No(valor);
        }

        if (valor < atual.valor) {
            atual.esquerda = inserirRecursivo(atual.esquerda, valor);
        } else if (valor > atual.valor) {
            atual.direita = inserirRecursivo(atual.direita, valor);
        }

        return atual;
    }

    // Método para encontrar o menor valor
    public int buscarMenor() {

        if (raiz == null) {
            throw new IllegalStateException("A árvore está vazia!");
        }

        No atual = raiz;

        while (atual.esquerda != null) {
            atual = atual.esquerda;
        }

        return atual.valor;
    }
}


