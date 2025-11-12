package org.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ItemStorage {

    public void criarTabela(){
        String sql = """
            CREATE TABLE IF NOT EXISTS item (
            id INT AUTO_INCREMENT PRIMARY KEY,
            nome VARCHAR(255) NOT NULL,
            preco_base DOUBLE,
            tipo VARCHAR(50),
            preco_final DOUBLE,
            imposto DOUBLE
            );
            """;

        try (Connection conexao = ConexaoBanco.getConnection();
            Statement stmt = conexao.createStatement()) {

            stmt.execute(sql);
            System.out.println("Tabela criada com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao criar banco");
        }
    }

    public void salvarItem(ItemVendavel item){
        String sql = "INSERT INTO item (nome, preco_base, tipo, preco_final, imposto) VALUES(?,?,?,?,?)";

        try (Connection conexao = ConexaoBanco.getConnection();
             PreparedStatement pstmt = conexao.prepareStatement(sql)) {

            pstmt.setString(1,item.getNome());
            pstmt.setDouble(2,item.getPrecoBase());
            pstmt.setString(3,item.getTipo());
            pstmt.setDouble(4,item.calcularPrecoFinal());
            pstmt.setDouble(5,item.calcularImpostos());

            int linhas = pstmt.executeUpdate();
            System.out.println("Item salvo com sucesso!"+linhas+"linha.");
        } catch (SQLException e){
            System.out.println("Falha ao inserir item");
        }
    }

    public void buscarTodosItens(){
        String sql = "SELECT * FROM item";
        List<ItemVendavel> listaItens = new ArrayList<>();

        try (Connection conexao = ConexaoBanco.getConnection();
        PreparedStatement pstmt = conexao.prepareStatement(sql);
        ResultSet rs = pstmt.executeQuery()){

            while (rs.next()){
                String nomeItem = rs.getString("nome");
                double precoBase = rs.getDouble("preco_base");
                String tipo = rs.getString("tipo");

                switch(tipo) {
                    case "Fisico":
                        ProdutoFisico produtoFisico = new ProdutoFisico(nomeItem, precoBase);
                        listaItens.add(produtoFisico);
                        break;
                    case "Digital":
                        ServicoDigital servicoDigital = new ServicoDigital(nomeItem, precoBase);
                        listaItens.add(servicoDigital);
                        break;
                    default:
                        System.out.println("Tipo desconhecido!");
                        break;
                }
            }

            for (ItemVendavel item : listaItens){
                System.out.printf("Nome: %s | Preço base: %f | Preço Final: %f | Imposto: %f \n",item.getNome(),item.getPrecoBase(),item.calcularPrecoFinal(), item.calcularImpostos());
            }

        } catch (SQLException e){
            System.out.println("Falha ao buscar itens.");
        }
    }

    public void atualizarPrecoBase(int id, double novoPrecoBase){
        String sql = "UPDATE item SET preco_base = ? WHERE id = ?";

        try (Connection conexao = ConexaoBanco.getConnection();
        PreparedStatement pstmt = conexao.prepareStatement(sql)) {

            pstmt.setDouble(1,novoPrecoBase);
            pstmt.setInt(2,id);

            pstmt.executeUpdate();
            System.out.println("Preço atualizado com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar preço");
        }
    }

    public void deletarItem(int id){
        String sql = "DELETE FROM item WHERE id = ?";

        try (Connection conexao = ConexaoBanco.getConnection();
        PreparedStatement pstmt = conexao.prepareStatement(sql)){
             pstmt.setInt(1,id);

             pstmt.executeUpdate();
            System.out.println("Item deletado com sucesso!");

        } catch (SQLException e){
            System.out.println("Erro ao deletar item");
        }
    }
}
