package org.example;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        ItemStorage itens = new ItemStorage();
        Scanner scanner = new Scanner(System.in);

        itens.criarTabela();

        System.out.println("Adicione os dados do produto:");
        System.out.println("Nome:");
        String nome = scanner.next();

        System.out.println("Preço Base:");
        double preco = scanner.nextDouble();

        System.out.println("Peso em Kg:");
        double peso = scanner.nextDouble();

        ProdutoFisico novoProduto = new ProdutoFisico(nome, preco, peso);

        itens.salvarItem(novoProduto);

        itens.buscarTodosItens();

    }
}
