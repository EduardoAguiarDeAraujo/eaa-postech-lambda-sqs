package br.eng.eaa.lambda;

public class OutputProcessamento {

    private String descricao;
    private int valor;
    private String codigoTransacao;

    public OutputProcessamento() {
    }

    public OutputProcessamento(String descricao, int valor, String codigoTransacao) {
        this.descricao = descricao;
        this.valor = valor;
        this.codigoTransacao = codigoTransacao;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

    public String getCodigoTransacao() {
        return codigoTransacao;
    }

    public void setCodigoTransacao(String codigoTransacao) {
        this.codigoTransacao = codigoTransacao;
    }
}
