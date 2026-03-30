package inicio;
import entidades.*;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<User> listaUser = new ArrayList<>();
        ArrayList<Livro> biblioteca = new ArrayList<>();
        ArrayList<Emprestimo> emprestimos = new ArrayList<>();

        Livro l1 = new Livro("Livro Teste", "Autor Teste", "Editora", "1", "Drama", 2020, 5);
        User u1 = new User("João", "123", 20, "Rua A", "email", "999", 1);

        biblioteca.add(l1);
        listaUser.add(u1);

        EmprestimoService es = new EmprestimoService();
        LivroService ls = new LivroService();
        UserService us = new UserService();

        System.out.println("=== TESTE EMPRÉSTIMO ===");
        es.registroEmprestimo(listaUser, biblioteca, emprestimos);

        System.out.println("Total empréstimos: " + emprestimos.size());

        System.out.println("\n=== TESTE VISUALIZAÇÃO ===");
        es.visualizar(emprestimos);

        System.out.println("\n=== TESTE DEVOLUÇÃO ===");
        es.registroDevolucao(emprestimos);

        System.out.println("\n=== FIM DOS TESTES ===");

        // =========================
        // SE QUISER RODAR O MENU
        // =========================

         Bibliotecario b = new Bibliotecario();
         b.OpcaoMenu();
    }
}