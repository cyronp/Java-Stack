class EditorTexto {
    private String textoAtual;
    private Pilha pilhaDesfazer;
    private Pilha pilhaRefazer;

    public EditorTexto(int capacidadeMemoria) {
        this.textoAtual = "";
        this.pilhaDesfazer = new Pilha(capacidadeMemoria);
        this.pilhaRefazer = new Pilha(capacidadeMemoria);
    }

    public void inserirTexto(String novoTexto) {
        pilhaDesfazer.inserir(textoAtual);
        pilhaRefazer.limpar();
        textoAtual += novoTexto;
        System.out.println("Texto:" + textoAtual);
    }

    public void desfazer() {
        if (!pilhaDesfazer.vazia()) {
            pilhaRefazer.inserir(textoAtual);
            textoAtual = pilhaDesfazer.remover();
            System.out.println("Desfazer:" + textoAtual);
        } else {
            System.out.println("Nada para desfazer.");
        }
    }

    public void refazer() {
        if (!pilhaRefazer.vazia()) {
            pilhaDesfazer.inserir(textoAtual);
            textoAtual = pilhaRefazer.remover();
            System.out.println("Refazer:" + textoAtual);
        } else {
            System.out.println("Nada para refazer");
        }
    }
}