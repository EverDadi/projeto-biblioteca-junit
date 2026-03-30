package entidades;
import java.util.ArrayList;
import java.util.Scanner;

public class UserService extends Service {

    private Scanner leitor = new Scanner(System.in);
    private Scanner entradaInt = new Scanner(System.in);
    private Scanner entradaSt = new Scanner(System.in);

    public void cadastroInterativo(ArrayList<User> listaUser) {
        System.out.println("Informe o nome:");
        String nome = entradaSt.nextLine();

        System.out.println("Informe a idade:");
        int idade = entradaInt.nextInt();
        entradaSt.nextLine(); 

        System.out.println("Informe o CPF:");
        String cpf = entradaSt.nextLine();

        System.out.println("Informe o ID:");
        int id = entradaInt.nextInt();
        entradaSt.nextLine(); 

        System.out.println("Informe o Email:");
        String email = entradaSt.nextLine();

        System.out.println("Informe o Telefone:");
        String telefone = entradaSt.nextLine();

        System.out.println("Informe o Endereço:");
        String endereco = entradaSt.nextLine();

        User novoUser = new User(nome, cpf, idade, endereco, email, telefone, id);
        cadastro(listaUser, novoUser);
    }
    
    // MÉTODO PARA O MAIN
    public void menuCadastro(ArrayList<User> listaUser) {
        System.out.println("Informe o nome:");
        String nome = leitor.nextLine();
        
        System.out.println("Informe a idade:");
        int idade = leitor.nextInt();
        leitor.nextLine(); 

        User novo = new User(nome, "cpf_vazio", idade, "rua", "email", "999", 1);
        cadastro(listaUser, novo);
    }

    // MÉTODO PARA O TESTE

    public boolean cadastro(ArrayList<User> listaUser, User user) {
        if (user.getIdade() >= 15) {
            listaUser.add(user);
            return true;
        }
        return false;
    }

    public void excluir(ArrayList<User> listaUser) {
        System.out.println("Informe o ID do usuário que deseja excluir: ");
        int idTemp = entradaInt.nextInt();
        entradaSt.nextLine();
        for (User user : listaUser) {
            if (user.getId() == idTemp) {
                listaUser.remove(user);
                System.out.println("Usuário desvinculado!");
                return;
            }
        }
        System.out.println("Usuário não encontrado!");
    }

    public void visualizar(ArrayList<User> listaUser) {
        System.out.println("Informe o ID do usuário que deseja visualizar: ");
        int idTemp = entradaInt.nextInt();
        entradaSt.nextLine();
        for (User user : listaUser) {
            if (user.getId() == idTemp) {
                System.out.println("_______________________________________________");
                System.out.printf("Nome: %s\nIdade: %d\nCPF: %s\nID: %d\nTelefone: %s\nEmail: %s\nEndereço: %s",
                        user.getNome(), user.getIdade(), user.getCpf(), user.getId(), user.getTelefone(), user.getEmail(), user.getEndereco());

                String status;
                System.out.println("\n\nEmpréstimos Registrados.");
                for (Emprestimo emprestimo : user.getHistoricoEmprestimo()) {
                    if (emprestimo != null) {
                        status = emprestimo.isDevolvido() ? "Devolvido" : "Encaminhado";
                        System.out.println("\nNome: " + emprestimo.getUsuario().getNome() +
                                "\nLivro: " + emprestimo.getLivro().getTitulo() +
                                "\nData de Empréstimo: " + emprestimo.getDataEmprestimo() +
                                "\nData de Devolução: " + emprestimo.getDataDevolucao() +
                                "\nStatus: " + status);
                        System.out.println("_______________________________________________");
                    }
                }
                if (user.getHistoricoEmprestimo()[0] == null) {
                    System.out.println("Usuário não possui empréstimos realizados!");
                    System.out.println("_______________________________________________");
                }
                return;
            }
        }
        System.out.println("Usuário não encontrado!");
    }
}