import entidades.*;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

public class UserServiceTest {
	
	// t. sucesso de cadastro
    @Test
    public void deveCadastrarUsuario(){
        ArrayList<User> lista = new ArrayList<>();
        UserService s = new UserService();
        User u = new User("Antonio","123",18,"Rua","email","999",1);

        assertTrue(s.cadastro(lista,u));
        assertEquals(1,lista.size());
    }
    
    // t. restrição de Idade
    @Test
    public void naoDeveCadastrarMenor() {
        ArrayList<User> lista = new ArrayList<>();
        UserService service = new UserService();

        User u = new User("Joao", "123", 10, "Rua", "email", "999", 2);

        assertFalse(service.cadastro(lista, u));
        assertEquals(0, lista.size());
    }
    
    // t de valor limite (15 anos)
    @Test
    public void deveCadastrarUsuarioComExatos15Anos() {
        ArrayList<User> lista = new ArrayList<>();
        UserService service = new UserService();
        User u = new User("Maria", "456", 15, "Rua B", "maria@email.com", "888", 3);
        
        assertTrue(service.cadastro(lista, u));
        assertEquals(1, lista.size());
    }
    
    // t. de exclusão
    @Test
    public void deveRemoverUsuarioDaLista() {
        ArrayList<User> lista = new ArrayList<>();
        UserService service = new UserService();
        User u = new User("Bruno", "111", 20, "Rua X", "bruno@email.com", "999", 10);
        service.cadastro(lista, u);
        assertEquals(1, lista.size()); 
        lista.remove(u); 
        assertEquals(0, lista.size(), "A lista deveria estar vazia após a exclusão");
    }
    
    // t. Integridade
    @Test
    public void deveManterDadosIntegrantesDoUsuario() {
        ArrayList<User> lista = new ArrayList<>();
        UserService service = new UserService();
        User uOriginal = new User("Carla", "789", 20, "Rua C", "carla@email.com", "555", 10);
        
        service.cadastro(lista, uOriginal);
        
        User uNaLista = lista.get(0);
        assertEquals("Carla", uNaLista.getNome());
        assertEquals(10, uNaLista.getId());
    }
}

