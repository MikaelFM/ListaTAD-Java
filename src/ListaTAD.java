public class ListaTAD {
    private Nodo head, tail;
    private int length;

    public ListaTAD() {
        head = null;
        tail = null;
        length = 0;
    }

    public int tamanho() {
        return length;
    }

    public boolean estaVazia() {
        return length == 0;
    }

    public void imprime() {
        Nodo aux = head;
        while (aux != null) {
            System.out.println(aux.item);
            aux = aux.next;
        }
    }

    public void imprimeReverso() {
        Nodo aux = tail;
        while (aux != null) {
            System.out.println(aux.item);
            aux = aux.prev;
        }
    }

    public String toString() {
        Nodo aux = head;
        String str = "";
        while (aux != null) {
            if (aux != head) {
                str += ", ";
            }
            str += aux.item;
            aux = aux.next;
        }
        return str;
    }

    public int acessa(int pos) {
        if (pos < 0 || pos >= length) {
            throw new IndexOutOfBoundsException();
        }
        Nodo aux = head;
        for (int i = 0; i < pos; i++) {
            aux = aux.next;
        }
        return aux.item;
    }

    public void insereFinal(int elem) {
        Nodo novo = new Nodo(elem);
        if (estaVazia()) {
            head = novo;
        } else {
            novo.prev = tail;
            tail.next = novo;
        }
        tail = novo;
        length++;
    }

    public void insereInicio(int valor) {
        Nodo novo = new Nodo(valor);
        if (!estaVazia()) {
            novo.next = head;
            head.prev = novo;
        } else {
            tail = novo;
        }
        head = novo;
        length++;
    }

    public void insere(int pos, int valor) {
        if (pos < 0 || pos > length) {
            throw new IndexOutOfBoundsException();
        }
        if (pos == 0) {
            insereInicio(valor);
            return;
        }
        if (pos == length) {
            insereFinal(valor);
            return;
        }

        Nodo aux = head;
        for (int i = 0; i < pos; i++) {
            aux = aux.next;
        }

        Nodo novo = new Nodo(valor);
        novo.prev = aux.prev;
        novo.next = aux;
        aux.prev.next = novo;
        aux.prev = novo;
        length++;
    }

    public void removeFinal() {
        if (estaVazia()) {
            return;
        }
        if (length == 1) {
            head = null;
            tail = null;
            length = 0;
            return;
        }
        tail = tail.prev;
        tail.next = null;
        length--;
    }

    public void removeInicio() {
        if (estaVazia()) {
            return;
        }
        if (length == 1) {
            head = null;
            tail = null;
            length = 0;
            return;
        }
        head = head.next;
        head.prev = null;
        length--;
    }

    public void remove(int pos) {
        if (pos < 0 || pos >= length) {
            throw new IndexOutOfBoundsException();
        }
        if (pos == 0) {
            removeInicio();
            return;
        }
        if (pos == length - 1) {
            removeFinal();
            return;
        }

        Nodo aux = head;
        for (int i = 0; i < pos; i++) {
            aux = aux.next;
        }

        aux.prev.next = aux.next;
        aux.next.prev = aux.prev;
        length--;
    }

    public boolean pesquisa(int valor) {
        Nodo aux = head;
        for (int i = 0; i < length; i++) {
            if (aux.item == valor) {
                return true;
            }
            aux = aux.next;
        }
        return false;
    }

    public void altera(int pos, int valor) {
        if (pos < 0 || pos >= length) {
            throw new IndexOutOfBoundsException();
        }
        Nodo aux = head;
        for (int i = 0; i < pos; i++) {
            aux = aux.next;
        }
        aux.item = valor;
    }
}
