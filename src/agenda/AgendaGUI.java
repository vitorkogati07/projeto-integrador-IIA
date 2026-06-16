package agenda;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class AgendaGUI {
    
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {}

        AgendaTelefonica agenda = new AgendaTelefonica();

        Color fundoApple = Color.decode("#F2F2F7"); 
        Color azulApple = Color.decode("#007AFF");
        Color vermelhoApple = Color.decode("#FF3B30");  

        JFrame janela = new JFrame("Contatos");
        janela.setSize(380, 550); 
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.getContentPane().setBackground(fundoApple);
        
        JPanel painel = new JPanel();
        painel.setBackground(fundoApple);
       
        painel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        painel.setLayout(new GridLayout(6, 1, 15, 15));

        JLabel titulo = new JLabel("Agenda", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 34));
        titulo.setForeground(Color.DARK_GRAY);
        painel.add(titulo);

        JButton btnAdicionar = criarBotaoApple("Adicionar Contato", azulApple);
        JButton btnRemover = criarBotaoApple("Remover Contato", azulApple);
        JButton btnBuscar = criarBotaoApple("Buscar Contato", azulApple);
        JButton btnListar = criarBotaoApple("Listar Todos", azulApple);
        JButton btnSair = criarBotaoApple("Sair", vermelhoApple);

        btnAdicionar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nome = JOptionPane.showInputDialog(janela, "Nome do contato:");
                if (nome == null || nome.trim().isEmpty()) return; 
                
                String telefone = JOptionPane.showInputDialog(janela, "Telefone:");
                String email = JOptionPane.showInputDialog(janela, "E-mail:");

                Contato novoContato = new Contato(0, nome.trim(), telefone, email);
                agenda.adicionarContato(novoContato);
                JOptionPane.showMessageDialog(janela, "✅ Salvo com sucesso!");
            }
        });

        btnRemover.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nome = JOptionPane.showInputDialog(janela, "Nome para remover:");
                if (nome != null && !nome.trim().isEmpty()) {
                    agenda.removerContato(nome.trim());
                    JOptionPane.showMessageDialog(janela, "Comando enviado para o banco de dados.");
                }
            }
        });

        btnBuscar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nome = JOptionPane.showInputDialog(janela, "Nome para buscar:");
                if (nome != null && !nome.trim().isEmpty()) {
                    agenda.buscarContato(nome.trim());
                    JOptionPane.showMessageDialog(janela, "Verifique o terminal do VS Code para ver o resultado.");
                }
            }
        });

        btnListar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                agenda.listarContatos();
                JOptionPane.showMessageDialog(janela, "A lista completa foi exibida no terminal do VS Code.");
            }
        });

        btnSair.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        painel.add(btnAdicionar);
        painel.add(btnRemover);
        painel.add(btnBuscar);
        painel.add(btnListar);
        painel.add(btnSair);

        janela.add(painel);
        janela.setLocationRelativeTo(null);
        janela.setVisible(true);
    }

    private static JButton criarBotaoApple(String texto, Color corFundo) {
        JButton btn = new JButton(texto);
        btn.setBackground(corFundo);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 15));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
}