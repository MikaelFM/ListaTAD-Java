public class Main {
    public static void main(String[] args) {
        ListaTAD lista = new ListaTAD();

        System.out.println("lista está vazia? " + lista.estaVazia());

        lista.insereInicio(5);
        lista.insereFinal(20);
        lista.insere(1, 10);
        lista.insereFinal(30);
        lista.insere(2, 15);

        System.out.println("Lista impressa:");
        lista.imprime();

        System.out.println("Lista reversa:");
        lista.imprimeReverso();

        System.out.println("toString(): " + lista);

        System.out.println("Elemento na posição 2: " + lista.acessa(2));

        lista.altera(2, 17);
        System.out.println("Lista após alterar posição 2 para 17:");
        lista.imprime();

        System.out.println("A lista contém o número 20? " + lista.pesquisa(20));
        System.out.println("A lista contém o número 100? " + lista.pesquisa(100));

        lista.removeInicio();
        System.out.println("Lista após remover o primeiro elemento:");
        lista.imprime();

        lista.removeFinal();
        System.out.println("Lista após remover o último elemento:");
        lista.imprime();

        lista.remove(1);
        System.out.println("Lista após remover o elemento da posição 1:");
        lista.imprime();

        System.out.println("Tamanho da lista: " + lista.tamanho());
    }
}
