public class Main {

    public static void main(String[] args) {

        ArvoreBinaria arvore = new ArvoreBinaria();

        arvore.inserir(50);
        arvore.inserir(30);
        arvore.inserir(05);
        arvore.inserir(20);
        arvore.inserir(40);
        arvore.inserir(10);
        arvore.inserir(60);

        System.out.println("Menor valor da árvore: " + arvore.buscarMenor());
    }
}

