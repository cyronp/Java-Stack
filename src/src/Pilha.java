public class Pilha {
    public int[] pilha;
    public int topo;
    public int tamanho;

    public Pilha(int tamanho) {
        this.pilha = new int[tamanho];
        this.topo = -1;
        this.tamanho = tamanho;
    }
    public void Inserir(int valor) {
        if (topo < tamanho - 1) {
            topo++;
            pilha[topo] = valor;
        } else {
            System.out.println("A pilha esta cheia.");
        }
    }
    public void Remover() {
        if (topo >= 0) {
            int valorRemovido = pilha[topo];
            topo--;
            System.out.println("Valor removido: " + valorRemovido);
        } else {
            System.out.println("A pilha esta vazia.");
        }
    }

    public void Vazia(int tamanho) {
        if (tamanho == 0){
            System.out.println("A pilha esta vazia.");
        } else {
            System.out.println("A pilha não esta vazia.");
        }
    }
}
