public class Usuario {

    private int proximoId = 1;
    private int id;
    private String nome;

    public Usuario(String nome) {
        this.nome = nome;
        this.id = proximoId;
        proximoId++;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void showUsuario() {
        System.out.println("Usuário: " + nome + " (ID: " + id + ")");
    }
}

