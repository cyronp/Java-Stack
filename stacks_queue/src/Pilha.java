class Pilha {
    private String[] pilha;
    private int topo;
    private int tamanho;

    public Pilha(int tamanho) {
        this.tamanho = tamanho;
        this.pilha = new String[tamanho];
        this.topo = -1;
    }
    public void inserir(String valor) {
        if (topo < tamanho - 1) {
            topo++;
            pilha[topo] = valor;
        } else {
            System.out.println("A pilha esta cheia.");
        }
    }
    public String remover() {
        if (!vazia()) {
            String valorRemovido = pilha[topo];
            topo--;
            return valorRemovido;
        }
        return null;
    }

    public boolean vazia() {
        return topo == -1;
    }

    public void limpar() {
        topo = -1;
    }
}
