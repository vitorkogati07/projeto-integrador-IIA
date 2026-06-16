package agenda;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    private static final String URL = "jdbc:mysql://localhost:3306/agenda_puc";
    private static final String USUARIO = "root";
    private static final String SENHA = "1234";

    public static Connection conectar() {
        try {
            return DriverManager.getConnection(URL, USUARIO, SENHA);
        } catch (SQLException e) {
            System.out.println("Erro ao conectar com o banco de dados: " + e.getMessage());
            return null;
        }
    }
    public static void main(String[] args) {
        Connection conexao = conectar();
        if (conexao != null) {
            System.out.println("SUCESSO! A ponte com o MySQL está pronta e funcionando.");
        }
    }
}
