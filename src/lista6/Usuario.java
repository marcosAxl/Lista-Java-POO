package lista6;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

class Usuario {
    private final String email;
    private final String nome;
    private final String senha;

    public Usuario(String email, String nome, String senha) {
        this.email = email;
        this.nome = nome;
        this.senha = senha;
    }

    public String getEmail() { return email; }
    public String getNome()  { return nome; }
    public String getSenha() { return senha; }

    @Override
    public String toString() {
        return "Nome: " + nome + " | Email: " + email;
    }
}

class GerenciadorUsuarios {
    private final Map<String, Usuario> usuarios = new LinkedHashMap<>();

    public boolean inserir(Usuario u) {
        String chave = u.getEmail().trim().toLowerCase();
        if (usuarios.containsKey(chave)) {
            return false;
        }
        usuarios.put(chave, u);
        return true;
    }

    public boolean remover(String email) {
        return usuarios.remove(email.trim().toLowerCase()) != null;
    }

    public void listar() {
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
            return;
        }
        usuarios.values().forEach(System.out::println);
    }
}

class SistemaUsuarios {
    public static void main(String[] args) {
        GerenciadorUsuarios gerenciador = new GerenciadorUsuarios();
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n1 - Inserir | 2 - Listar | 3 - Remover | 0 - Sair");
            System.out.print("Opção: ");
            opcao = Integer.parseInt(sc.nextLine());

            switch (opcao) {
                case 1 -> {
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Senha: ");
                    String senha = sc.nextLine();
                    if (gerenciador.inserir(new Usuario(email, nome, senha))) {
                        System.out.println("Usuário cadastrado!");
                    } else {
                        System.out.println("Erro: e-mail já cadastrado.");
                    }
                }
                case 2 -> gerenciador.listar();
                case 3 -> {
                    System.out.print("Email do usuário a remover: ");
                    String email = sc.nextLine();
                    System.out.println(gerenciador.remover(email)
                            ? "Usuário removido." : "Usuário não encontrado.");
                }
                case 0 -> System.out.println("Encerrando...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);

        sc.close();
    }
}