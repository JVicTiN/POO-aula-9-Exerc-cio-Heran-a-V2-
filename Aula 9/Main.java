import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static int contarEmprestimosAtivosUsuario(ArrayList<Emprestimo> emprestimos, Usuario usuario) {
        int contador = 0;

        for (Emprestimo e : emprestimos) {
            if (e.getUsuario() == usuario && e.isAtivo()) {
                contador++;
            }
        }

        return contador;
    }

    public static Emprestimo realizarEmprestimo(ArrayList<Emprestimo> emprestimos, Usuario usuario, Publicacao publicacao) {

        if (publicacao.isEmprestada()) {
            System.out.println("A publicação já está emprestada.");
            return null;
        } else {
            int qtdAtivos = contarEmprestimosAtivosUsuario(emprestimos, usuario);

            if (!usuario.podePegarEmprestimo(qtdAtivos)) {
                System.out.println("O usuário não pode pegar novo empréstimo.");
                return null;
            } else {
                Emprestimo novo = new Emprestimo(publicacao, usuario);
                publicacao.setEmprestada(true);
                emprestimos.add(novo);

                System.out.println("Empréstimo realizado com sucesso para " + usuario.getNome());
                return novo;
            }
        }
    }

    public static void devolverEmprestimo(Emprestimo emprestimo) {
        if (emprestimo != null && emprestimo.isAtivo()) {
            double multa = emprestimo.devolver();
            System.out.println("Devolução realizada com sucesso.");
            System.out.println("Multa: R$ " + multa);
        } else {
            System.out.println("Empréstimo inválido ou já encerrado.");
        }
    }

    public static void listarEmprestimos(ArrayList<Emprestimo> emprestimos) {
        if (emprestimos.isEmpty()) {
            System.out.println("Não há empréstimos registrados.");
        } else {
            for (int i = 0; i < emprestimos.size(); i++) {
                Emprestimo e = emprestimos.get(i);

                System.out.println("Código: " + i);
                System.out.println("Usuário: " + e.getUsuario().getNome());
                System.out.println("Publicação: " + e.getPublicacao().getTitulo());
                System.out.println("Renovações: " + e.getRenovacoes());
                System.out.println("Status: " + (e.isAtivo() ? "Ativo" : "Encerrado"));
                System.out.println("---------------------------");
            }
        }
    }

    public static void mostrarPublicacoesParaEmprestimo(ArrayList<Publicacao> publicacoes) {
        for (int i = 0; i < publicacoes.size(); i++) {
            System.out.println(i + " - " + publicacoes.get(i).getTitulo()
                    + " (" + publicacoes.get(i).getTipo() + ")"
                    + " | Emprestada: " + (publicacoes.get(i).isEmprestada() ? "Sim" : "Não"));
        }
    }

    public static void mostrarUsuariosParaEmprestimo(ArrayList<Usuario> usuarios) {
        for (int i = 0; i < usuarios.size(); i++) {
            System.out.println(i + " - " + usuarios.get(i).getNome()
                    + " (" + usuarios.get(i).getTipoUsuario() + ")");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Biblioteca biblioteca = new Biblioteca("Biblioteca Central", "Rua Estelionato, 171");

        ArrayList<Publicacao> publicacoes = new ArrayList<>();
        ArrayList<Usuario> usuarios = new ArrayList<>();
        ArrayList<Emprestimo> emprestimos = new ArrayList<>();

        int opcao = 0;

        while (opcao != 11) {
            System.out.println("\n========== MENU ==========");
            System.out.println("1 - Exibir dados da biblioteca");
            System.out.println("2 - Cadastrar usuário comum");
            System.out.println("3 - Cadastrar usuário especial");
            System.out.println("4 - Cadastrar livro");
            System.out.println("5 - Cadastrar artigo");
            System.out.println("6 - Cadastrar tese");
            System.out.println("7 - Realizar empréstimo");
            System.out.println("8 - Renovar empréstimo");
            System.out.println("9 - Devolver publicação");
            System.out.println("10 - Listar empréstimos");
            System.out.println("11 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    biblioteca.exibirDados();
                    break;

                case 2:
                    System.out.print("Nome: ");
                    String nomeComum = sc.nextLine();

                    System.out.print("Telefone: ");
                    String telefoneComum = sc.nextLine();

                    System.out.print("Email: ");
                    String emailComum = sc.nextLine();

                    System.out.print("CPF: ");
                    String cpfComum = sc.nextLine();

                    Usuario usuarioComum = new UsuarioComum(nomeComum, telefoneComum, emailComum, cpfComum);
                    usuarios.add(usuarioComum);

                    System.out.println("Usuário comum cadastrado com sucesso.");
                    break;

                case 3:
                    System.out.print("Nome: ");
                    String nomeEspecial = sc.nextLine();

                    System.out.print("Telefone: ");
                    String telefoneEspecial = sc.nextLine();

                    System.out.print("Email: ");
                    String emailEspecial = sc.nextLine();

                    System.out.print("CPF: ");
                    String cpfEspecial = sc.nextLine();

                    Usuario usuarioEspecial = new UsuarioEspecial(nomeEspecial, telefoneEspecial, emailEspecial, cpfEspecial);
                    usuarios.add(usuarioEspecial);

                    System.out.println("Usuário especial cadastrado com sucesso.");
                    break;

                case 4:
                    System.out.print("Título do livro: ");
                    String tituloLivro = sc.nextLine();

                    System.out.print("Data de publicação: ");
                    String dataLivro = sc.nextLine();

                    System.out.print("Valor da multa: ");
                    double multaLivro = sc.nextDouble();

                    System.out.print("Número da edição: ");
                    int edicao = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nome da editora: ");
                    String editora = sc.nextLine();

                    System.out.print("ISBN: ");
                    String isbn = sc.nextLine();

                    Livro livro = new Livro(tituloLivro, dataLivro, multaLivro, edicao, editora, isbn);
                    publicacoes.add(livro);

                    System.out.println("Livro cadastrado com sucesso.");
                    break;

                case 5:
                    System.out.print("Título do artigo: ");
                    String tituloArtigo = sc.nextLine();

                    System.out.print("Data de publicação: ");
                    String dataArtigo = sc.nextLine();

                    System.out.print("Valor da multa: ");
                    double multaArtigo = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Resumo: ");
                    String resumoArtigo = sc.nextLine();

                    Artigo artigo = new Artigo(tituloArtigo, dataArtigo, multaArtigo, resumoArtigo);
                    publicacoes.add(artigo);

                    System.out.println("Artigo cadastrado com sucesso.");
                    break;

                case 6:
                    System.out.print("Título da tese: ");
                    String tituloTese = sc.nextLine();

                    System.out.print("Data de publicação: ");
                    String dataTese = sc.nextLine();

                    System.out.print("Valor da multa: ");
                    double multaTese = sc.nextDouble();

                    System.out.print("Número de páginas: ");
                    int numeroPaginas = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Resumo: ");
                    String resumoTese = sc.nextLine();

                    System.out.print("Data da defesa: ");
                    String dataDefesa = sc.nextLine();

                    System.out.print("Instituição: ");
                    String instituicao = sc.nextLine();

                    System.out.print("Nome do autor da tese: ");
                    String nomeAutor = sc.nextLine();

                    System.out.print("Titulação do autor: ");
                    String titulacaoAutor = sc.nextLine();

                    Autor autorTese = new Autor(nomeAutor, titulacaoAutor);

                    Tese tese = new Tese(tituloTese, dataTese, multaTese, numeroPaginas, resumoTese, dataDefesa, instituicao, autorTese);

                    publicacoes.add(tese);

                    System.out.println("Tese cadastrada com sucesso.");
                    break;

                case 7:
                    if (usuarios.isEmpty() || publicacoes.isEmpty()) {
                        System.out.println("É necessário cadastrar pelo menos um usuário e uma publicação.");
                    } else {
                        System.out.println("\n--- USUÁRIOS DISPONÍVEIS ---");
                        mostrarUsuariosParaEmprestimo(usuarios);
                        System.out.print("Digite o código do usuário: ");
                        int codUsuario = sc.nextInt();

                        System.out.println("\n--- PUBLICAÇÕES DISPONÍVEIS ---");
                        mostrarPublicacoesParaEmprestimo(publicacoes);
                        System.out.print("Digite o código da publicação: ");
                        int codPublicacao = sc.nextInt();
                        sc.nextLine();

                        if (codUsuario >= 0 && codUsuario < usuarios.size() && codPublicacao >= 0 && codPublicacao < publicacoes.size()) {

                            realizarEmprestimo(emprestimos, usuarios.get(codUsuario), publicacoes.get(codPublicacao));
                        } 
                        else {
                            System.out.println("Código inválido.");
                        }
                    }
                    break;

                case 8:
                    if (emprestimos.isEmpty()) {
                        System.out.println("Não há empréstimos cadastrados.");
                    } else {
                        listarEmprestimos(emprestimos);
                        System.out.print("Digite o código do empréstimo para renovar: ");
                        int codRenovar = sc.nextInt();
                        sc.nextLine();

                        if (codRenovar >= 0 && codRenovar < emprestimos.size()) {
                            Emprestimo e = emprestimos.get(codRenovar);

                            if (e.isAtivo()) {
                                e.renovar();
                            } else {
                                System.out.println("Esse empréstimo já está encerrado.");
                            }
                        } else {
                            System.out.println("Código inválido.");
                        }
                    }
                    break;

                case 9:
                    if (emprestimos.isEmpty()) {
                        System.out.println("Não há empréstimos cadastrados.");
                    } else {
                        listarEmprestimos(emprestimos);
                        System.out.print("Digite o código do empréstimo para devolução: ");
                        int codDevolver = sc.nextInt();
                        sc.nextLine();

                        if (codDevolver >= 0 && codDevolver < emprestimos.size()) {
                            devolverEmprestimo(emprestimos.get(codDevolver));
                        } else {
                            System.out.println("Código inválido.");
                        }
                    }
                    break;

                case 10:
                    listarEmprestimos(emprestimos);
                    break;

                case 11:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
        }

        sc.close();
    }
}