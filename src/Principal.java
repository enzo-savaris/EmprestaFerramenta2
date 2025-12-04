import excecoes.FerramentaIndisponivelException;
import java.util.ArrayList;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Catalogo catalogo = new Catalogo();
        Categoria eletrica = new Categoria("Elétrica");
        Categoria manual = new Categoria("Manual");

        catalogo.adicionarFerramenta(new Ferramenta("Furadeira", eletrica));
        catalogo.adicionarFerramenta(new Ferramenta("Serrote", manual));
        catalogo.adicionarFerramenta(new Ferramenta("Parafusadeira", eletrica));

        ArrayList<Usuario> usuarios = new ArrayList<>();

        int opc = 0;

        while (opc != 4) {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Cadastrar usuário");
            System.out.println("2 - Listar ferramentas");
            System.out.println("3 - Emprestar ferramenta");
            System.out.println("4 - Sair");
            System.out.print("Escolha: ");

            try {
                opc = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Entrada inválida! Digite um número.");
                continue;
            }

            switch (opc) {

                case 1:
                    System.out.print("Nome do usuário: ");
                    String nome = sc.nextLine();
                    usuarios.add(new Usuario(nome));
                    System.out.println("Usuário cadastrado!");
                    break;

                case 2:
                    System.out.println("\n--- FERRAMENTAS ---");
                    int idx = 0;
                    for (Ferramenta f : catalogo.getFerramentas()) {
                        System.out.println(idx + " - " + f);
                        idx++;
                    }
                    break;

                case 3:
                    try {
                        System.out.println("\n--- Usuários ---");
                        for (int i = 0; i < usuarios.size(); i++) {
                            System.out.println(i + " - " + usuarios.get(i));
                        }

                        System.out.print("Escolha o usuário: ");
                        int uIndex = Integer.parseInt(sc.nextLine());
                        Usuario usuario = usuarios.get(uIndex);

                        System.out.println("\n--- Ferramentas ---");
                        for (int i = 0; i < catalogo.getFerramentas().size(); i++) {
                            System.out.println(i + " - " + catalogo.getFerramentas().get(i));
                        }

                        System.out.print("Escolha a ferramenta: ");
                        int fIndex = Integer.parseInt(sc.nextLine());
                        Ferramenta ferr = catalogo.getFerramentas().get(fIndex);

                        catalogo.emprestarFerramenta(usuario, ferr);

                        System.out.println("Ferramenta emprestada com sucesso!");

                    } catch (NumberFormatException e) {
                        System.out.println("Erro: você digitou algo que não é número!");
                    } catch (IndexOutOfBoundsException e) {
                        System.out.println("Erro: índice inválido!");
                    } catch (FerramentaIndisponivelException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }

        sc.close();
    }
}
