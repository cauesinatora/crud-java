import java.util.ArrayList;
import java.util.List;

public class UsuarioService {

    private List<Usuario> usuarios = new ArrayList<>();
    private int contadorId = 1;

    public void criar(String nome, String email) {
        Usuario usuario = new Usuario(contadorId++, nome, email);
        usuarios.add(usuario);
        System.out.println("Usuário criado com sucesso!");
    }

    public void listar() {
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
            return;
        }

        for (Usuario u : usuarios) {
            System.out.println(u);
        }
    }

    public void atualizar(int id, String nome, String email) {
        for (Usuario u : usuarios) {
            if (u.getId() == id) {
                u.setNome(nome);
                u.setEmail(email);
                System.out.println("Usuário atualizado!");
                return;
            }
        }
        System.out.println("Usuário não encontrado.");
    }

    public void deletar(int id) {
        usuarios.removeIf(u -> u.getId() == id);
        System.out.println("Usuário removido (se existia).");
    }
}
