package br.eng.eaa.lambda;

public class InputModel {

    private String descricao;
    private int valor;
    private String codigoTransacao;

    public InputModel() {
    }

    public InputModel(String descricao, int valor, String codigoTransacao) {
        this.descricao = descricao;
        this.valor = valor;
        this.codigoTransacao = codigoTransacao;
    }

    public InputModel(String descricao, int valor) {
        this.descricao = descricao;
        this.valor = valor;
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
