//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        Livro livro1 = new Livro("o senhor dos aneis", "j.r.r. tolkien", 1954);
        Livro livro2 = new Livro("fundação", "isaac asimov", 1951);
        Livro livro3 = new Livro("dom casmurro", "machado de assis", 1899);

        biblioteca.adicionarLivro(livro1);
        biblioteca.adicionarLivro(livro2);
        biblioteca.adicionarLivro(livro3);

        Usuario usuario1 = new Usuario("vini");
        Usuario usuario2 = new Usuario("bosca");

        biblioteca.emprestarLivro("fundação", usuario1);
        biblioteca.emprestarLivro("fundação", usuario2);
        biblioteca.emprestarLivro("dom casmurro", usuario2);

        biblioteca.showLivrosDisponiveis();

        biblioteca.showLivrosIndisponiveis();

        biblioteca.showLivrosPorTitulo("fund");

        biblioteca.showLivrosPorAutor("tolkien");

        biblioteca.devolverLivro("fundação");

        biblioteca.showLivrosDisponiveis();
        biblioteca.showLivrosIndisponiveis();

    }
}