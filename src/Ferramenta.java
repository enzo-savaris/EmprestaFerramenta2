public class Ferramenta {
    private String nome;
    private Categoria categoria;
    private boolean disponivel;

    public Ferramenta(String nome, Categoria categoria) {
        this.nome = nome;
        this.categoria = categoria;
        this.disponivel = true;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void emprestar() {
        disponivel = false;
    }

    public void devolver() {
        disponivel = true;
    }

    @Override
    public String toString() {
        return nome + " | Categoria: " + categoria +
                " | Disponível: " + (disponivel ? "Sim" : "Não");
    }
}
