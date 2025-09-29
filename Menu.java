import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Menu {
    private static List<Usuario> usuarios = new ArrayList<>();
    private static List<Receita> receitas = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n=== Quase Tudo Gostoso ===");
            System.out.println("1 - Adicionar Usuário");
            System.out.println("2 - Listar Usuários");
            System.out.println("3 - Adicionar Receita");
            System.out.println("4 - Listar Receitas");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1 -> adicionarUsuario(sc);
                case 2 -> listarUsuarios();
                case 3 -> adicionarReceita(sc);
                case 4 -> listarReceitas();
                case 0 -> System.out.println("Saindo... Até logo!");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        sc.close();
    }

    // adicionando usuário
    private static void adicionarUsuario(Scanner sc) {
        System.out.print("Digite o nome do usuário: ");
        String nome = sc.nextLine();

        System.out.print("Digite o email do usuário: ");
        String email = sc.nextLine();

        Usuario usuario = new Usuario(usuarios.size() + 1, nome, email);
        usuarios.add(usuario);

        System.out.println("Usuário adicionado com sucesso!");
    }

    // listando usuários
    private static void listarUsuarios() {
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
        } else {
            System.out.println("\n--- Usuários ---");
            for (Usuario u : usuarios) {
                System.out.println("ID: " + u.getIdUsuario() + " | Nome: " + u.getNome() + " | Email: " + u.getEmail());
            }
        }
    }

    // adicionando receita
    private static void adicionarReceita(Scanner sc) {
        if (usuarios.isEmpty()) {
            System.out.println("⚠️ Nenhum usuário cadastrado! Cadastre um usuário primeiro.");
            return;
        }

        System.out.print("Digite o título da receita: ");
        String titulo = sc.nextLine();

        System.out.print("Digite a descrição da receita: ");
        String descricao = sc.nextLine();

        System.out.println("Escolha o ID do usuário que cadastrou a receita:");
        listarUsuarios();
        int idUsuario = sc.nextInt();
        sc.nextLine();

        Usuario usuario = usuarios.stream()
                .filter(u -> u.getIdUsuario() == idUsuario)
                .findFirst()
                .orElse(null);

        if (usuario == null) {
            System.out.println("Usuário inválido!");
            return;
        }

        Receita receita = new Receita(receitas.size() + 1, titulo, descricao, usuario);
        receitas.add(receita);

        System.out.println("Receita adicionada com sucesso!");
    }

    // listando receitas
    private static void listarReceitas() {
        if (receitas.isEmpty()) {
            System.out.println("Nenhuma receita cadastrada.");
        } else {
            System.out.println("\n--- Receitas ---");
            for (Receita r : receitas) {
                System.out.println("ID: " + r.getIdReceita() +
                        " | Título: " + r.getTitulo() +
                        " | Autor: " + r.getUsuario().getNome());
            }
        }
    }
}
