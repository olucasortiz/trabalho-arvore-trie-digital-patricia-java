package po;

public class Fila {
    private No[] vetor;
    private int inicio;
    private int fim;
    private int total;
    private int tamanhoMaximo;

    public Fila(int tamanho) {
        tamanhoMaximo = tamanho;
        vetor = new No[tamanhoMaximo];
        inicio = 0;
        fim = 0;
        total = 0;
    }

    public boolean vazia() {
        return total == 0;
    }

    public boolean cheia() {
        return total == tamanhoMaximo;
    }

    public void enfileirar(No no) {
        if (!cheia()) {
            vetor[fim] = no;
            fim = fim + 1;
            if (fim == tamanhoMaximo) {
                fim = 0;
            }
            total = total + 1;
        } else {
            System.out.println("Erro: Fila cheia!");
        }
    }

    public No desenfileirar() {
        No item = null;
        if (!vazia()) {
            item = vetor[inicio];
            inicio = inicio + 1;
            if (inicio == tamanhoMaximo) {
                inicio = 0;
            }
            total = total - 1;
        }
        return item;
    }
}