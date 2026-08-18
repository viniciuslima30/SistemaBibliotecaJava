import java.util.ArrayList;

public class Biblioteca {
    
    // instanceia os arraylist aqui se não fica null
    private ArrayList<Livro> livros = new ArrayList<>();
    private ArrayList<Usuario> usuarios = new ArrayList<>();

    public ArrayList<Usuario> getUsuarios() {
        return usuarios;
    }

    public Livro buscarLivro(String titulo) {
        Livro livro = null;
        for (Livro l : livros) {
            if (l.getTitulo().equalsIgnoreCase(titulo)) {
                livro = l;
                break;
            }
        }
        return livro;
    }

    public Usuario buscarUsuario(String nomeUsuario) {
        Usuario usuario = null;
        for (Usuario u : usuarios) {
            if (u.getUsuario().equalsIgnoreCase(nomeUsuario)) {
                usuario = u;
                break;
            }
        }
        return usuario;
    }

    public void cadastrarLivro(String titulo, String autor, int ano) {
        System.out.println("Livro " + titulo + " cadastrado com sucesso.");
        Livro novoLivro = new Livro(titulo, autor, ano);
        this.livros.add(novoLivro);
    }

    public void cadastrarUsuario(String nome) {
        System.out.println("Usuário " + nome + " cadastrado com sucesso.");
        Usuario novoUsuario = new Usuario(nome);
        this.usuarios.add(novoUsuario);
    }

    public void listarLivros() {
        for (Livro livro : livros) {
            System.out.println("");
            System.out.println("Titulo: " + livro.getTitulo());
            System.out.println("Autor: " + livro.getAutor());
            System.out.println("Ano: " + livro.getAno());
            if (livro.isEmprestado()) {
                System.out.println("Emprestado: SIM");
            } else {
                System.out.println("Emprestado: NÃO");
            }
        }
    }

    public void listarDisponiveis() {
        for (Livro livro : livros) {
            if (!livro.isEmprestado()) {
                System.out.println("Titulo: " + livro.getTitulo());
                System.out.println("Autor: " + livro.getAutor());
                System.out.println("Ano: " + livro.getAno());
                System.out.println("Emprestado: NÃO");
            }
        }
    }

    public void listarEmprestados() {
        for (Livro livro : livros) {
            if (livro.isEmprestado()) {
                System.out.println("Titulo: " + livro.getTitulo());
                System.out.println("Autor: " + livro.getAutor());
                System.out.println("Ano: " + livro.getAno());
                System.out.println("Emprestado: SIM");
            }
        }
    }

    public void emprestarLivro(String titulo, String usuario) {
        Livro livroEncontrado = buscarLivro(titulo);

        if (livroEncontrado == null) {
            System.out.println("Livro não encontrado!");
        }

        Usuario usuarioEncontrado = buscarUsuario(usuario);

        if (usuarioEncontrado == null) {
            System.out.println("Usuário não encontrado!");
        }

        if (livroEncontrado != null && usuarioEncontrado != null) {
            usuarioEncontrado.adicionarLivro(livroEncontrado);
        }
    }

    public void devolverLivro(String titulo, String usuario) {
        Livro livroEncontrado = buscarLivro(titulo);

        if (livroEncontrado == null) {
            System.out.println("Livro não encontrado!");
        }

        Usuario usuarioEncontrado = buscarUsuario(usuario);

        if (usuarioEncontrado == null) {
            System.out.println("Usuário não encontrado!");
        }

        if (livroEncontrado != null && usuarioEncontrado != null) {
            usuarioEncontrado.removerLivro(livroEncontrado);
        }
    }

}
