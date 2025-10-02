import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

    private List<Livro> livros = new ArrayList<>();

    public void adicionarLivro(Livro livro) {
        livros.add(livro);
    }

    public void emprestarLivro(String titulo, Usuario usuario) {
        for (int i = 0; i < livros.size(); i++) {
            Livro livro = livros.get(i);
            if (livro.getTitulo().equalsIgnoreCase(titulo) == true) {
                if (livro.isDisponivel() == true) {
                    livro.setDisponivel(false);
                    livro.setAlugador(usuario);
                    System.out.println("livro emprestado para " + usuario.getNome() + "!");
                    return;
                } else {
                    System.out.println("este livro está indisponível!");
                    return;
                }
            }
        }
        System.out.println("livro não encontrado!");
    }

    public void devolverLivro(String titulo) {
        for (int i = 0; i < livros.size(); i++) {
            Livro livro = livros.get(i);
            if (livro.getTitulo().equalsIgnoreCase(titulo) == true) {
                if (livro.isDisponivel() == false) {
                    Usuario antigo = livro.getAlugador();
                    livro.setAlugador(null);
                    if (livro.temReservas() == true) {
                        Usuario proximo = livro.removerProximaReserva();
                        livro.setAlugador(proximo);
                        System.out.println("livro devolvido por " + antigo.getNome() +
                                " e emprestado automaticamente para " + proximo.getNome());
                    } else {
                        livro.setDisponivel(true);
                        System.out.println("livro devolvido por " + antigo.getNome());
                    }
                    return;
                } else {
                    System.out.println("este livro já está disponível!");
                    return;
                }
            }
        }
        System.out.println("livro não encontrado!");
    }

    public void listarLivrosDisponiveis() {
        boolean algum = false;
        for (int i = 0; i < livros.size(); i++) {
            Livro livro = livros.get(i);
            if (livro.isDisponivel() == true) {
                livro.showLivro();
                algum = true;
            }
        }
        if (algum == false) {
            System.out.println("nenhum livro disponível no momento.");
        }
    }

    public void showLivrosDisponiveis() {
        System.out.println("relatório de livros disponíveis:");
        boolean algum = false;
        for (int i = 0; i < livros.size(); i++) {
            Livro livro = livros.get(i);
            if (livro.isDisponivel() == true) {
                System.out.println("- " + livro.getTitulo() + " - " + livro.getAutor());
                algum = true;
            }
        }
        if (algum == true) {
            System.out.println("----------------------------");
        } else {
            System.out.println("nenhum livro disponível.");
            System.out.println("----------------------------");
        }
    }

    public void showLivrosIndisponiveis() {
        System.out.println("relatório de livros indisponíveis:");
        boolean algum = false;
        for (int i = 0; i < livros.size(); i++) {
            Livro livro = livros.get(i);
            if (livro.isDisponivel() == false) {
                System.out.print("- " + livro.getTitulo() + " - " + livro.getAutor());
                if (livro.getAlugador() != null) {
                    System.out.print(" (emprestado para " + livro.getAlugador().getNome() + ")");
                }
                System.out.println();
                algum = true;
            }
        }
        if (algum == true) {
            System.out.println("----------------------------");
        } else {
            System.out.println("nenhum livro indisponível.");
            System.out.println("----------------------------");
        }
    }

    public void showLivrosPorTitulo(String titulo) {
        System.out.println("relatório de livros com título contendo '" + titulo + "':");
        boolean algum = false;
        for (int i = 0; i < livros.size(); i++) {
            Livro livro = livros.get(i);
            if (livro.getTitulo().toLowerCase().contains(titulo.toLowerCase()) == true) {
                System.out.println("- " + livro.getTitulo() + " - " + livro.getAutor());
                algum = true;
            }
        }
        if (algum == true) {
            System.out.println("----------------------------");
        } else {
            System.out.println("nenhum livro encontrado com esse título.");
            System.out.println("----------------------------");
        }
    }

    public void showLivrosPorAutor(String autor) {
        System.out.println("relatório de livros do autor '" + autor + "':");
        boolean livroExiste = false;
        for (int i = 0; i < livros.size(); i++) {
            Livro livro = livros.get(i);
            if (livro.getAutor().toLowerCase().contains(autor.toLowerCase()) == true) {
                System.out.println("- " + livro.getTitulo() + " - " + livro.getAutor());
                livroExiste = true;
            }
        }
        if (livroExiste == true) {
            System.out.println("----------------------------");
        } else {
            System.out.println("nenhum livro encontrado desse autor.");
            System.out.println("----------------------------");
        }
    }
}
