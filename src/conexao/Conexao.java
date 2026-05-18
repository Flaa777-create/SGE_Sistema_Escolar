package conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    
    // Caminho do banco de dados (usando o SEI_DB que criamos)
    private static final String URL = "jdbc:mysql://localhost:3306/SEI_DB";
    private static final String USER = "root"; // usuário padrão do seu MySQL
    private static final String PASSWORD = "123456";// 

    public static Connection getConexao() {
        try {
            // Tenta estabelecer a conexão com os dados fornecidos
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            System.out.println("Erro ao conectar com o banco de dados: " + e.getMessage());
            return null;
        }
    }
}