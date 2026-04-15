public class Emprestimo {
    private Publicacao publicacao;
    private Usuario usuario;
    private int renovacoes;
    private boolean ativo;

    public Emprestimo(Publicacao publicacao, Usuario usuario) {
        this.publicacao = publicacao;
        this.usuario = usuario;
        this.renovacoes = 0;
        this.ativo = true;
    }

    public Publicacao getPublicacao() {
        return publicacao;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public int getRenovacoes() {
        return renovacoes;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void renovar() {
        if (ativo) {
            renovacoes++;
            System.out.println("Renovação realizada com sucesso.");
            System.out.println("Total de renovações: " + renovacoes);
        } else {
            System.out.println("O empréstimo já foi encerrado.");
        }
    }

    public double calcularMulta() {
        if (renovacoes <= 3) {
            return 0;
        }
        return (renovacoes - 3) * publicacao.getValorMulta();
    }

    public double devolver() {
        ativo = false;
        publicacao.setEmprestada(false);
        return calcularMulta();
    }
}