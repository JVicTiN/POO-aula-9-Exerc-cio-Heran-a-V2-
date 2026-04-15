public class UsuarioEspecial extends Usuario {

    public UsuarioEspecial(String nome, String telefone, String email, String cpf) {
        super(nome, telefone, email, cpf);
    }

    @Override
    public String getTipoUsuario() {
        return "Usuário Especial";
    }

    @Override
    public boolean podePegarEmprestimo(int quantidadeEmprestimosAtivos) {
        return true;
    }
}