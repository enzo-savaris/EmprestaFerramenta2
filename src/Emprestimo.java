public class Emprestimo {
    private Usuario usuario;
    private Ferramenta ferramenta;

    public Emprestimo(Usuario usuario, Ferramenta ferramenta) {
        this.usuario = usuario;
        this.ferramenta = ferramenta;
    }

    @Override
    public String toString() {
        return "Empréstimo: " + usuario.getNome() +
                " pegou " + ferramenta.toString();
    }
}
