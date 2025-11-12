package org.example;

public class ProdutoFisico extends ItemVendavel implements Tributavel{

    private double pesoEmKg;

    public ProdutoFisico(String nome, double precoBase, double pesoEmKg){
        super(nome,precoBase);
        this.pesoEmKg = pesoEmKg;
    }

    public ProdutoFisico(String nome, double precoBase){
        super(nome,precoBase);
    }

    @Override
    public double calcularPrecoFinal() {
        return getPrecoBase()+(pesoEmKg*3.50);
    }

    @Override
    public String getTipo() {
        return "Fisico";
    }

    @Override
    public double calcularImpostos() {
        return getPrecoBase()*0.05;
    }
}
