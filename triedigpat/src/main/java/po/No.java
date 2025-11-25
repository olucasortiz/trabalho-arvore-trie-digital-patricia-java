package po;

public class No {
    private String palavra;
    private boolean flag;
    private No[] vLig;
    public No(String palavra) {
        vLig = new No[26];
        setPalavra(palavra);
        flag = true;
    }

    public String getPalavra() {
        return palavra;
    }

    public void setPalavra(String palavra) {
        this.palavra = palavra;
    }

    public boolean isFlag() {
        return flag;
    }

    public void setFlag(boolean flag) {
        this.flag = flag;
    }

    public No getvLig(int pos) {
        return vLig[pos];
    }

    public void setvLig(No vlig, int pos) {
        vLig[pos] = vlig;
    }
}
