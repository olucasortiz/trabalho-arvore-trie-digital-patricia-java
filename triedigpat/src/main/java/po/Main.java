package po;

public class Main {
    public static void main(String[] args) {
        PatriciaComprimida arvore = new PatriciaComprimida();

        System.out.println("Inserindo carga de dados...");

        // Inserindo as palavras do exemplo do PDF
        arvore.inserir("bear");
        arvore.inserir("bell");
        arvore.inserir("bid");
        arvore.inserir("bull");
        arvore.inserir("buy");
        arvore.inserir("sell");
        arvore.inserir("stock");
        arvore.inserir("stop");

        // Inserindo palavras extras para cumprir o requisito de "dezenas"
        arvore.inserir("batata");
        arvore.inserir("bala");
        arvore.inserir("bola");
        arvore.inserir("bolo");
        arvore.inserir("bule");
        arvore.inserir("casa");
        arvore.inserir("casamento");
        arvore.inserir("caso");
        arvore.inserir("cazar"); // com z para testar
        arvore.inserir("zebra");
        arvore.inserir("zebu");
        arvore.inserir("rato");
        arvore.inserir("ratoeira");
        arvore.inserir("amora");
        arvore.inserir("amor");
        arvore.inserir("amar");

        // ITEM B: Mostra os nós nível a nível (Obrigatório do PDF)
        arvore.imprimirNivelANivel();

        // VISUALIZAÇÃO EXTRA (Para você ver a estrutura real)

    }
}