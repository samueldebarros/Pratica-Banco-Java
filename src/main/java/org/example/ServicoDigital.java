package org.example;

public class ServicoDigital extends ItemVendavel{
    private int duracaoMeses;

    public ServicoDigital(String nome, double precoBase, int duracaoMeses){
        super(nome,precoBase);
        this.duracaoMeses = duracaoMeses;
    }

    public ServicoDigital(String nome, double precoBase){
        super(nome,precoBase);
        this.duracaoMeses = duracaoMeses;
    }

    @Override
    public double calcularPrecoFinal() {
        return getPrecoBase()*duracaoMeses;
    }

    @Override
    public String getTipo() {
        return "Digital";
    }
}
