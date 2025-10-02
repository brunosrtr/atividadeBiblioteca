import java.util.ArrayList;
import java.util.List;

public class Livro {
    private String titulo;
    private String autor;
    private int anoPublicacao;
    private boolean disponivel;
    private Usuario alugador;
    private List<Usuario> filaReservas;

    public Livro(String titulo, String autor, int anoPublicacao) {
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
        this.disponivel = true;
        this.alugador = null;
        this.filaReservas = new ArrayList<>();
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public Usuario getAlugador() {
        return alugador;
    }

    public List<Usuario> getFilaReservas() {
        return filaReservas;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setAnoPublicacao(int anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public void setFilaReservas(List<Usuario> filaReservas) {
        this.filaReservas = filaReservas;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public void setAlugador(Usuario alugador) {
        this.alugador = alugador;
        if (alugador==null) {
            this.disponivel = true;
        } else {
            this.disponivel = false;
        }
    }

    public void adicionarReserva(Usuario usuario) {
        filaReservas.add(usuario);
    }

    public Usuario removerProximaReserva() {
        if (!filaReservas.isEmpty()) {
            return filaReservas.remove(0);
        }
        return null;
    }

    public boolean temReservas() {
        return !filaReservas.isEmpty();
    }

    public void showLivro() {
        System.out.println("título: " + titulo);
        System.out.println("autor: " + autor);
        System.out.println("ano: " + anoPublicacao);
        if (disponivel) {
            System.out.println("status: disponível");
        } else {
            System.out.println("status: emprestado para " + alugador.getNome());
        }
        System.out.println("reservas na fila: " + filaReservas.size());
        System.out.println("------------------------");
    }
}
