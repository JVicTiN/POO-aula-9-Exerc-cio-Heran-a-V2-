public class Tese extends Publicacao {
    private int numeroPaginas;
    private String resumo;
    private String dataDefesa;
    private String instituicao;
    private Autor autor;

    public Tese(String titulo, String dataPublicacao, double valorMulta, int numeroPaginas, String resumo, String dataDefesa, String instituicao, Autor autor) {
        super(titulo, dataPublicacao, valorMulta);
        this.numeroPaginas = numeroPaginas;
        this.resumo = resumo;
        this.dataDefesa = dataDefesa;
        this.instituicao = instituicao;
        this.autor = autor;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public String getResumo() {
        return resumo;
    }

    public String getDataDefesa() {
        return dataDefesa;
    }

    public String getInstituicao() {
        return instituicao;
    }

    public Autor getAutor() {
        return autor;
    }

    @Override
    public String getTipo() {
        return "Tese";
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("Tipo: " + getTipo());
        System.out.println("Título: " + getTitulo());
        System.out.println("Data de publicação: " + getDataPublicacao());
        System.out.println("Número de páginas: " + numeroPaginas);
        System.out.println("Resumo: " + resumo);
        System.out.println("Data da defesa: " + dataDefesa);
        System.out.println("Instituição: " + instituicao);
        System.out.println("Autor: " + autor);
        System.out.println("Valor da multa: R$ " + getValorMulta());
    }
}