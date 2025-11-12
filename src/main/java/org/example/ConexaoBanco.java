package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBanco {
    public static Connection getConnection(){
        String banco = "jdbc:h2:./biblioteca_db";
        String user = "sa";
        String password = "";

        try {
            return DriverManager.getConnection(banco, user, password);
        } catch (SQLException e){
            throw new RuntimeException("Erro ao conectar ao banco de dados", e);
        }
    }
}