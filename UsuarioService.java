import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

class Usuario {
    private Long id;
    private String nome;
    private String email;

    public Usuario(Long id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return "ID: " + id + " | Nome: " + nome + " | Email: " + email;
    }
}

public class UsuarioService {
    private List<Usuario> usuarios = new ArrayList<>();
    private long proximoId = 1;

    // CREATE
    public Usuario criar(String nome, String email) {
        Usuario novo = new Usuario(proximoId++, nome, email);
        usuarios.add(novo);
        return novo;
    }

    // READ
    public List<Usuario> buscarTodos() {
        return new ArrayList<>(usuarios);
    }

    public Optional<Usuario> buscarPorId(Long id) {
        return usuarios.stream().filter(u -> u.getId().equals(id)).findFirst();
    }

    // UPDATE
    public boolean atualizar(Long id, String novoNome, String novoEmail) {
        return buscarPorId(id).map(u -> {
            u.setNome(novoNome);
            u.setEmail(novoEmail);
            return true;
        }).orElse(false);
    }

    // DELETE
    public boolean deletar(Long id) {
        return usuarios.removeIf(u -> u.getId().equals(id));
    }

    public static void teste() {
        UsuarioService api = new UsuarioService();
        
        System.out.println("--- Criando Usuários ---");
        api.criar("Neymar", "meninoney@gmail.com");
        api.criar("Djalminha", "djalma@gmail.com");

        System.out.println("Lista: " + api.buscarTodos());

        System.out.println("--- Atualizando ID 1 ---");
        api.atualizar(1L, "Neymar Jr", "meninoney.jr@gmail.com");

        System.out.println("--- Deletando ID 2 ---");
        api.deletar(2L);

        System.out.println("Lista Final: " + api.buscarTodos());
    }

    public static void main(String[] args) {
        teste();
    }
}