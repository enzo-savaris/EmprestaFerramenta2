import excecoes.FerramentaIndisponivelException;
import java.util.ArrayList;

public class Catalogo {

    private ArrayList<Ferramenta> ferramentas = new ArrayList<>();
    private ArrayList<Emprestimo> emprestimos = new ArrayList<>();

    public void adicionarFerramenta(Ferramenta f) {
        ferramentas.add(f);
    }

    public ArrayList<Ferramenta> getFerramentas() {
        return ferramentas;
    }

    public ArrayList<Emprestimo> getEmprestimos() {
        return emprestimos;
    }

    public void emprestarFerramenta(Usuario u, Ferramenta f)
            throws FerramentaIndisponivelException {

        if (!f.isDisponivel()) {
            throw new FerramentaIndisponivelException(
                    "Erro: a ferramenta já está emprestada!"
            );
        }

        f.emprestar();
        emprestimos.add(new Emprestimo(u, f));
    }
}
