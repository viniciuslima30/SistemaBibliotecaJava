// o livro só sabe o que ele é

public class Livro {

    private String titulo;
    private String autor;
    private int ano;
    private boolean emprestado;

    public Livro(String titulo, String autor, int ano) {
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        this.emprestado = false;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAno() {
        return ano;
    }

    public boolean isEmprestado() {
        return emprestado;
    }

    public boolean emprestar() {
        if (this.emprestado) {
            System.out.println("Livro já está imprestado para alguém."); // não consegue emprestar o livro
            return true;
        } else {
            System.out.println("Você emprestou o livro com sucesso.");
            this.emprestado = true;
            return false;
        }
    }

    public void devolver() {
        System.out.println("É possível devolver o livro.");
        this.emprestado = false;
        
    }
}
