package agenda;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AgendaTelefonica {


    public void adicionarContato(Contato contato) {
    
        String sql = "INSERT INTO contatos (nome, telefone, email) VALUES (?, ?, ?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, contato.getNome());
            stmt.setString(2, contato.getTelefone());
            stmt.setString(3, contato.getEmail());
            
            stmt.executeUpdate(); 
            System.out.println("✅ Contato salvo com sucesso no banco de dados!");
            
        } catch (SQLException e) {
            System.out.println("❌ Erro ao adicionar contato: " + e.getMessage());
        }
    }

    public void listarContatos() {
        String sql = "SELECT * FROM contatos";
        
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) { 
            
            System.out.println("\n--- Lista de Contatos ---");
            boolean temContatos = false;
            
            while (rs.next()) { 
                temContatos = true;
                System.out.println("ID: " + rs.getInt("id") + 
                                   " | Nome: " + rs.getString("nome") + 
                                   " | Telefone: " + rs.getString("telefone") + 
                                   " | E-mail: " + rs.getString("email"));
            }
            
            if (!temContatos) {
                System.out.println("A agenda está vazia.");
            }
            System.out.println("-------------------------");
            
        } catch (SQLException e) {
            System.out.println("❌ Erro ao listar contatos: " + e.getMessage());
        }
    }

    public void removerContato(String nome) {
        String sql = "DELETE FROM contatos WHERE nome = ?";
        
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, nome);
            
            int linhasAfetadas = stmt.executeUpdate();
            if (linhasAfetadas > 0) {
                System.out.println("✅ Contato '" + nome + "' removido com sucesso!");
            } else {
                System.out.println("⚠️ Contato não encontrado.");
            }
            
        } catch (SQLException e) {
            System.out.println("❌ Erro ao remover contato: " + e.getMessage());
        }
    }

    public Contato buscarContato(String nome) {
        String sql = "SELECT * FROM contatos WHERE nome = ?";
        Contato contatoEncontrado = null;
        
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, nome);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                contatoEncontrado = new Contato(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("telefone"),
                    rs.getString("email")
                );
                System.out.println("✅ Encontrado: " + contatoEncontrado.getNome() + " | Tel: " + contatoEncontrado.getTelefone() + " | E-mail: " + contatoEncontrado.getEmail());
            } else {
                System.out.println("⚠️ Contato não encontrado.");
            }
            
        } catch (SQLException e) {
            System.out.println("❌ Erro ao buscar contato: " + e.getMessage());
        }
        
        return contatoEncontrado;
    }
}