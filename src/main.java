import java.util.Scanner;

    public class main {

        public static void main(String[] args) {
            Biblioteca biblioteca = new Biblioteca();
            Scanner scanner = new Scanner(System.in);

            //Adicionando alguns livros e usuarios para teste
            biblioteca.adicionarLivro(new Livro("Alice"));
            biblioteca.adicionarLivro(new Livro("Raimbow"));
            biblioteca.adicionarUsuario(new Usuario("julia"));
            biblioteca.adicionarUsuario(new Usuario("Jose "));

            //Interação com o usuario
           
            while (true) {
                System.out.println("1. Alugar livro");
                System.out.println("2. Devolver livro");
                System.out.println("3. Sair");
                System.out.print(" Escolha uma opção");
                int opcao = scanner.nextInt();
                scanner.nextLine(); // Consumir a nova linha

                if (opcao == 1) {
                    System.out.print("Digite o nome do usuário: ");
                    String nomeUsuario = scanner.nextLine();
                    Usuario usuario = biblioteca.buscarUsuario(nomeUsuario);


                    if (usuario != null) {
                        System.out.print("Digite o título do livro: ");
                        String tituloLivro = scanner.nextLine();
                        Livro livro = biblioteca.buscarLivro(tituloLivro);

                        if (livro != null) {

                            usuario.alugarlivro(livro);
                        } else {
                            System.out.println("Livro não encontrado.");
                        }

                    } else {
                        System.out.println("Usuario não encontrado");
                    }

                } else if (opcao == 2) {

                    System.out.print("Digite o nome do usuário: ");
                    String nomeUsuario = scanner.nextLine();
                    Usuario usuario = biblioteca.buscarUsuario(nomeUsuario);

                    if (usuario != null) {
                        usuario.devolverLivro();
                    } else {
                        System.out.println("Usuario não encontrado.");
                    }
                } else if (opcao == 3) {
                    System.out.println("Saindo....");
                    break;
                } else {
                    System.out.println("Opção inválida.");
            }
            }

           scanner.close();
        }
    }