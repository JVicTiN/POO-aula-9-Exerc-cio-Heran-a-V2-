public class Livro extends Publicacao {
    private int numeroEdicao;
    private String editora;
    private String isbn;

    public Livro(String titulo, String dataPublicacao, double valorMulta, int numeroEdicao, String editora, String isbn) {
        super(titulo, dataPublicacao, valorMulta);
        this.numeroEdicao = numeroEdicao;
        this.editora = editora;
        this.isbn = isbn;
    }

    public int getNumeroEdicao() {
        return numeroEdicao;
    }

    public String getEditora() {
        return editora;
    }

    public String getIsbn() {
        return isbn;
    }

    @Override
    public String getTipo() {
        return "Livro";
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("Tipo: " + getTipo());
        System.out.println("Título: " + getTitulo());
        System.out.println("Data de publicação: " + getDataPublicacao());
        System.out.println("Edição: " + numeroEdicao);
        System.out.println("Editora: " + editora);
        System.out.println("ISBN: " + isbn);
        System.out.println("Valor da multa: R$ " + getValorMulta());
    }
}