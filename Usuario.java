import java.util.ArrayList;

public class Usuario {

    private String nome;
    private ArrayList<Livro> livrosEmprestados = new ArrayList<>(); // Livros que ele pegou

    public Usuario(String nome) {
        this.nome = nome;
    }

    public String getUsuario() {
        return nome;
    }

    public ArrayList<Livro> getLivrosEmprestados() {
        return livrosEmprestados;
    }

    public void adicionarLivro(Livro livro) {
        boolean emprestado = livro.emprestar(); // objeto já se auto referencia se usar o this
        if (!emprestado) {
            livrosEmprestados.add(livro);
        }
    }

    public void removerLivro(Livro livro) {
        boolean encontrado = false;
        for (Livro l : livrosEmprestados) {
            if (l.getTitulo().equalsIgnoreCase(livro.getTitulo())) { // usuario realmente tem o livro {usuario: vinicius, livros: ben 10}
                encontrado = true;
                l.devolver();
                livrosEmprestados.remove(livro); // objeto já se auto referencia se usar o this
                break;
            }
        }
        if (!encontrado) {
            System.out.println("Você não tem posse desse livro para devolvê-lo");
        }    
    }

    public void mostrar() {
        for (Livro info : livrosEmprestados) {
            System.out.println(info.getTitulo());
        }
    }
}
