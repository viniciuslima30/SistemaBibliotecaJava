/*
======== Biblioteca ========

1 - Cadastrar livro

2 - Cadastrar usuário

3 - Listar livros

4 - Emprestar livro

5 - Devolver livro

6 - Livros disponíveis

7 - Livros emprestados

0 - Sair

Livro livro1 = new Livro("Dom Casmurro", "Machado de Assis", 2010);
Livro livro2 = new Livro("Ben 10", "Tenison", 2005);
Livro livro3 = new Livro("Grande Sertão: Veredas", "João Guimarães Rosa", 1956);

*/

import java.util.Scanner;

public class Main {

    public static void mostrarMenu() {

        System.out.println(
            """
        ======== Biblioteca ========
        1 - Cadastrar livro
        2 - Cadastrar usuário
        3 - Listar livros
        4 - Emprestar livro
        5 - Devolver livro
        6 - Livros disponíveis
        7 - Livros emprestados
        0 - Sair        
            """
        );
    }

    public static int escolherOperacao(Scanner scanner) {
        System.out.print("Digite o número correspondente a ação desejada: ");
        int valor = 0;
        while (true) {
            if (scanner.hasNextLine()) {
                String escolha = scanner.nextLine().trim();
                try {
                    int escolhaFormatada = Integer.parseInt(escolha); // erro: NumberFormatException

                    if (escolhaFormatada >= 0 && escolhaFormatada <= 7) {
                        valor = escolhaFormatada;
                        break;
                    } else {
                        System.out.print("Digite um número valido entre 0 e 7: ");
                    }
                } catch (NumberFormatException e) {
                    System.out.print("Digite um número valido entre 0 e 7: ");
                }
            }
        }
        return valor;
    }

    //MÉTODO CORRETO
    public static void criarLivro(Scanner scanner, Biblioteca biblioteca) {

        String titulo = "";
        String autor = "";
        String ano = "";

        System.out.print("Digite o titulo do livro: ");
        while (titulo.isEmpty()) {
            
            titulo = scanner.nextLine().trim();
        }    

        System.out.print("Digite o nome do autor: ");
        while (autor.isEmpty()) {
            String nome = scanner.nextLine().trim();

            if (nome.matches("^[\\p{L} ]+$")) {
                autor = nome;
            } else {
                System.out.print("Digite o nome somente com letras do alfabeto: ");
            }
        }

        System.out.print("Digite o ano de lançamento do livro: ");
        while (ano.isEmpty()) {
            String anoLivro = scanner.nextLine().trim();

            if (anoLivro.matches("^[0-9]+$")) {
                ano = anoLivro;
            } else {
                System.out.print("Digite o ano apenas com números: ");
            }
        }

        biblioteca.cadastrarLivro(titulo, autor, Integer.parseInt(ano));
    }

    // MÉTODO CORRETO
    public static void criarUsuario(Scanner scanner, Biblioteca biblioteca) {
        
        String nome = "";

        System.out.print("Digite o nome do usuário: ");
        while (nome.isEmpty()) {
            String nomeTemp = scanner.nextLine().trim();

            if (nomeTemp.matches("^[\\p{L} ]+$")) {
                nome = nomeTemp;
            } else {
                System.out.print("Digite o nome somente com letras do alfabeto: ");
            }
        }

        biblioteca.cadastrarUsuario(nome);
    }

    //MÉTODO CORRETO
    public static void emprestarLivro(Scanner scanner, Biblioteca biblioteca) {

        String titulo = "";
        String usuario = "";
        
        System.out.print("Digite o titulo do livro: ");
        while (titulo.isEmpty()) {
            titulo = scanner.nextLine().trim();
        }

        System.out.print("Digite o nome do usuário: ");
        while (usuario.isEmpty()) {
            String usuarioTemp = scanner.nextLine();

            if (usuarioTemp.matches("^[\\p{L} ]+$")) {
                usuario = usuarioTemp;
            } else {
                System.out.print("Digite o nome somente com letras do alfabeto: ");
            }
        }

        biblioteca.emprestarLivro(titulo, usuario);
    }

    //MÉTODO CORRETO
    public static void devolverLivro(Scanner scanner, Biblioteca biblioteca) {

        String titulo = "";
        String usuario = "";

        System.out.print("Digite o titulo do livro: ");
        while (titulo.isEmpty()) {
            titulo = scanner.nextLine().trim();
        }

        System.out.print("Digite o nome do usuário: ");
        while (usuario.isEmpty()) {
            String nomeTemp = scanner.nextLine().trim();

            if (nomeTemp.matches("^[\\p{L} ]+$")) {
                usuario = nomeTemp;
            } else {
                System.out.print("Digite o nome somente com letras do alfabeto: ");
            }
        }

        biblioteca.devolverLivro(titulo, usuario);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();

        boolean logado = true;
        while (true) {
            mostrarMenu();
            
            int escolha = escolherOperacao(scanner);
            
            switch (escolha) {
                case 0 -> {
                    System.out.println("Saindo do sistema da biblioteca...");
                    logado = false;
                }
                case 1 -> {
                    criarLivro(scanner, biblioteca);
                }
                case 2 -> {
                    criarUsuario(scanner, biblioteca);
                }
                case 3 -> {
                    biblioteca.listarLivros();
                }
                case 4 -> {
                    emprestarLivro(scanner, biblioteca);
                }
                case 5 -> {
                    devolverLivro(scanner, biblioteca);
                }
                case 6 -> {
                    biblioteca.listarDisponiveis();
                }
                case 7 -> {
                    biblioteca.listarEmprestados();
                }
                default -> {
                    System.out.println("Digite uma opção de 0 a 7!");
                }
            }
            if (logado == false) {
                break;
            }
        }
    }
}