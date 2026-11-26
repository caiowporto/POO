package engtelecom.poo;

public class Livro {

    private int id;
    private String titulo;
    private boolean emprestado;

    public Livro(int id, String titulo, boolean emprestado) {
        this.id = id;
        this.titulo = titulo;
        this.emprestado = false;
    }
}
