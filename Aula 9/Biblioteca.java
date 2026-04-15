public class Biblioteca {
    private String nome;
    private String endereco;

    public Biblioteca(String nome, String endereco) {
        this.nome = nome;
        this.endereco = endereco;
    }

    public String getNome() {
        return nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void exibirDados() {
        System.out.println("Biblioteca: " + nome);
        System.out.println("Endereço: " + endereco);
    }
}