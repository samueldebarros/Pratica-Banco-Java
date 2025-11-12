package org.example;

public abstract class ItemVendavel {
    private String nome;
    private double precoBase;

    public ItemVendavel(String nome, double precoBase){
        this.nome = nome;
        this.precoBase = precoBase;
    }

    public abstract String getTipo();
    public abstract double calcularPrecoFinal();

    public double calcularImpostos(){
        return 0.0;
    }

    public String getNome() {
        return nome;
    }

    public double getPrecoBase() {
        return precoBase;
    }

    public void setPrecoBase(double precoBase) {
        this.precoBase = precoBase;
    }
}
