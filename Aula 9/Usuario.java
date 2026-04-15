public abstract class Usuario {
    private String nome;
    private String telefone;
    private String email;
    private String cpf;

    public Usuario(String nome, String telefone, String email, String cpf) {
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getEmail() {
        return email;
    }

    public String getCpf() {
        return cpf;
    }

    public abstract String getTipoUsuario();

    public abstract boolean podePegarEmprestimo(int quantidadeEmprestimosAtivos);
}