package agenda;

import java.util.Scanner;

public class AgendaTeste {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        AgendaTelefonica agenda = new AgendaTelefonica();
        int opcao = 0;

        System.out.println("=== Bem-vindo à Agenda Telefônica ===");

        while (opcao != 5) {
            System.out.println("\nEscolha uma opção:");
            System.out.println("1. Adicionar um novo contato.");
            System.out.println("2. Remover um contato existente.");
            System.out.println("3. Buscar um contato pelo nome.");
            System.out.println("4. Listar todos os contatos.");
            System.out.println("5. Sair do programa.");
            System.out.print("Opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println("\n--- Adicionar Novo Contato ---");
                    System.out.print("Digite o nome do contato: ");
                    String nome = scanner.nextLine();
                    
                    System.out.print("Digite o telefone do contato: ");
                    String telefone = scanner.nextLine();
                    
                    System.out.print("Digite o e-mail do contato: ");
                    String email = scanner.nextLine();
                    
                    Contato novoContato = new Contato(0, nome, telefone, email);
                    
                    agenda.adicionarContato(novoContato);
                    break;

                case 2:
                    System.out.println("\n--- Remover Contato ---");
                    System.out.print("Digite o nome exato do contato que deseja remover: ");
                    String nomeRemover = scanner.nextLine().trim();
                    
                    agenda.removerContato(nomeRemover);
                    break;

                case 3:
                    System.out.println("\n--- Buscar Contato ---");
                    System.out.print("Digite o nome exato do contato que deseja buscar: ");
                    String nomeBuscar = scanner.nextLine().trim();
                    
                    agenda.buscarContato(nomeBuscar);
                    break;

                case 4:
                    agenda.listarContatos();
                    break;

                case 5:
                    System.out.println("Saindo do programa... Até a próxima!");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        }
        
        scanner.close(); 
    }
}