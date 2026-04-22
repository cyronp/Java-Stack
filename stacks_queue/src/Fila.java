class Fila {
    Documento[] elementos;
    int inicio;
    int fim;
    int total;
    int capacidade;

    public Fila(int capacidade) {
        this.capacidade = capacidade;
        this.elementos = new Documento[capacidade];
        this.inicio = 0;
        this.fim = -1;
        this.total = 0;
    }

    public void enfileirar(Documento doc) {
        if (total < capacidade) {
            fim = (fim + 1) % capacidade;
            elementos[fim] = doc;
            total++;
        }
    }

    public Documento desenfileirar() {
        if (estaVazia()) return null;
        Documento doc = elementos[inicio];
        inicio = (inicio + 1) % capacidade;
        total--;
        return doc;
    }

    public boolean estaVazia() {
        return total == 0;
    }
}