package po;


public class PatriciaComprimida {

    public PatriciaComprimida(){
        this.raiz = new No("");
        this.raiz.setFlag(false);
    }
    private No raiz;
    public void inserir(String palavra) {
        No noAtual = raiz;
        String termo = palavra;
        boolean inserido = false;

        // Loop principal: roda enquanto a inserção não for concluída
        while (!inserido) {

            // 1-Calcular índice da primeira letra
            int indice = -1;
            if (termo.length() > 0) {
                // Converte para minúscula e subtrai 'a' para obter 0-25
                indice = termo.toLowerCase().charAt(0) - 'a';
            }
            if (indice >= 0 && indice < 26) {

                No filho = noAtual.getvLig(indice);
                if (filho == null) {
                    // Cria nó com o resto da palavra inteira
                    No novoNo = new No(termo);
                    noAtual.setvLig(novoNo, indice);

                    // Marca fim do processo
                    inserido = true;

                } else {
                    // CASO 2: COLISÃO
                    String palavraNo = filho.getPalavra();

                    // Calcula o tamanho da menor string para o loop de comparação
                    int tamMenor;
                    if (termo.length() < palavraNo.length()) {
                        tamMenor = termo.length();
                    } else {
                        tamMenor = palavraNo.length();
                    }

                    // Descobre o tamanho do prefixo comum (onde as letras são iguais)
                    int j = 0;
                    boolean diferencaEncontrada = false;

                    while (j < tamMenor && !diferencaEncontrada) {
                        if (termo.charAt(j) != palavraNo.charAt(j)) {
                            diferencaEncontrada = true;
                        } else {
                            j++;
                        }
                    }

                    // Analisa o resultado da comparação

                    // CENÁRIO A: O termo novo "cabe" dentro da palavra do nó ou é igual até o fim do nó
                    // Ex: Nó="banana", Inserindo="banana" (igual) ou Inserindo="bananas" (continua)
                    if (j == palavraNo.length()) {

                        // Se o termo acabou exatamente aqui
                        if (j == termo.length()) {
                            filho.setFlag(true); // Marca que aqui termina uma palavra
                            inserido = true;     // Finaliza
                        } else {
                            // Se sobrou letras no termo, precisamos descer na árvore
                            termo = termo.substring(j); // Pega o resto da palavra
                            noAtual = filho;     // Avança para o próximo nó
                            // O while vai rodar de novo na próxima iteração
                        }

                    } else {
                        // CENÁRIO B: DIVISÃO DE NÓ (Split) - Lógica da Patricia
                        // O prefixo comum é MENOR que a palavra do nó (divergência no meio)
                        // 1 -criar o no intermediário com a parte comum
                        String prefixoComum = palavraNo.substring(0, j);
                        No noSplit = new No(prefixoComum);
                        noSplit.setFlag(false); // Nó de passagem (a menos que seja alterado abaixo)

                        // 2- ajustar o no antigo para ter só o resto da palavra dele
                        String sufixoAntigo = palavraNo.substring(j);
                        filho.setPalavra(sufixoAntigo);

                        // 3 - Ligar o nó antigo ao novo nó split
                        int indiceSufixoAntigo = sufixoAntigo.toLowerCase().charAt(0) - 'a';
                        noSplit.setvLig(filho, indiceSufixoAntigo);

                        // 4 -tratar a parte nova (o que sobrou da palavra que esta inserindo)
                        if (j < termo.length()) {
                            String sufixoNovo = termo.substring(j);
                            No noNovo = new No(sufixoNovo);

                            int indiceSufixoNovo = sufixoNovo.toLowerCase().charAt(0) - 'a';
                            noSplit.setvLig(noNovo, indiceSufixoNovo);
                        } else {
                            // Se a palavra inserida acabou exatamente no split (ex: inseriu "casa" onde tinha "casar")
                            noSplit.setFlag(true);
                        }

                        // atualiza o noAtual para apontar para o nó dividido
                        noAtual.setvLig(noSplit, indice);

                        inserido = true;
                    }
                }
            } else {
                // Índice inválido (caractere estranho), encerra para não travar
                inserido = true;
            }
        }
    }
    public void imprimirNivelANivel() {
        System.out.println("\n=== IMPRESSÃO NÍVEL A NÍVEL ===");

        Fila fila = new Fila(1000);

        fila.enfileirar(raiz);

        while (!fila.vazia()) {
            No atual = fila.desenfileirar();

            if (atual == raiz) {
                System.out.print("<raiz> ");
            } else {
                System.out.print("[" + atual.getPalavra() + "] ");
            }

            for (int i = 0; i < 26; i++) {
                No filho = atual.getvLig(i);
                if (filho != null) {
                    fila.enfileirar(filho);
                }
            }
        }
        System.out.println("\n===============================");
    }


}
