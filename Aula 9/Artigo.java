public class Artigo extends Publicacao {
    private String resumo;

    public Artigo(String titulo, String dataPublicacao, double valorMulta, String resumo) {
        super(titulo, dataPublicacao, valorMulta);
        this.resumo = resumo;
    }

    public String getResumo() {
        return resumo;
    }

    @Override
    public String getTipo() {
        return "Artigo";
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("Tipo: " + getTipo());
        System.out.println("Título: " + getTitulo());
        System.out.println("Data de publicação: " + getDataPublicacao());
        System.out.println("Resumo: " + resumo);
        System.out.println("Valor da multa: R$ " + getValorMulta());
    }
}