class FilaImpressao {
    Fila fila;

    public FilaImpressao(int capacidade) {
        this.fila = new Fila(capacidade);
    }

    public void adicionarDocumento(String nome, int tamanho) {
        Documento novo = new Documento(nome, tamanho);
        fila.enfileirar(novo);
    }

    public void imprimirProximo() {
        Documento doc = fila.desenfileirar();
        if (doc != null) {
            System.out.println("Imprimindo: " + doc.nome + " tamanho:" + doc.tamanho);
        } else {
            System.out.println("Nenhum documento encontrado na fila.");
        }
    }

    public void mostrarFila() {
        System.out.println("Documentos aguardando: " + fila.total);
        for (int i = 0; i < fila.total; i++) {
            int index = (fila.inicio + i) % fila.capacidade;
            System.out.println( ">" + fila.elementos[index].nome);
        }
    }
}