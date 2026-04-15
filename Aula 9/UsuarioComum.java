public class UsuarioComum extends Usuario {

    public UsuarioComum(String nome, String telefone, String email, String cpf) {
        super(nome, telefone, email, cpf);
    }

    @Override
    public String getTipoUsuario() {
        return "Usuário Comum";
    }

    @Override
    public boolean podePegarEmprestimo(int quantidadeEmprestimosAtivos) {
        return quantidadeEmprestimosAtivos == 0;
    }
}