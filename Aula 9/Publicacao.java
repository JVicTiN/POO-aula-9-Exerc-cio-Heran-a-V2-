public abstract class Publicacao {
    private String titulo;
    private String dataPublicacao;
    private double valorMulta;
    private boolean emprestada;

    public Publicacao(String titulo, String dataPublicacao, double valorMulta) {
        this.titulo = titulo;
        this.dataPublicacao = dataPublicacao;
        this.valorMulta = valorMulta;
        this.emprestada = false;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDataPublicacao() {
        return dataPublicacao;
    }

    public double getValorMulta() {
        return valorMulta;
    }

    public boolean isEmprestada() {
        return emprestada;
    }

    public void setEmprestada(boolean emprestada) {
        this.emprestada = emprestada;
    }

    public abstract String getTipo();

    public abstract void exibirDetalhes();
}