import java.util.ArrayList;
import java.util.Scanner;

public class Inicio {
    static ArrayList<String> listaDeNomes = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int menu = 0;
        do {
            System.out.println("1 - Adicionar nome");
            System.out.println("2 - Listar nomes");
            System.out.println("3 - Excluir nome");
            System.out.println("4 - Atualizar nome");
            System.out.println("0 - Sair");
            menu = scanner.nextInt();
            scanner.nextLine();

            switch (menu) {
                case 1:
                    System.out.print("Digite seu nome: ");
                    String nomeAdicionar = scanner.nextLine();
                    listaDeNomes.add(nomeAdicionar);
                    System.out.println("Nome adicionado!");
                    break;

                case 2:
                    listarNomes();
                    break;

                case 3:
                    System.out.print("Digite o nome que deseja remover: ");
                    String nomeRemover = scanner.nextLine();
                    removerNome(nomeRemover);
                    break;

                case 4:
                    System.out.print("Digite o nome que deseja atualizar: ");
                    String nomeAntigo = scanner.nextLine();
                    System.out.print("Digite o novo nome: ");
                    String nomeNovo = scanner.nextLine();
                    atualizarNome(nomeAntigo, nomeNovo);
                    break;

                case 0:
                    System.out.println("Fechando...");
                    break;

                default:
                    System.out.println("Opção não existente");
                    break;
            }
        } while (menu != 0);
    }

    public static void listarNomes() {
        if (listaDeNomes.isEmpty()) {
            System.out.println("Nenhum nome cadastrado.");
            return;
        }
        System.out.println("Lista de nomes:");
        for (String nome : listaDeNomes) {
            System.out.println(" - " + nome);
        }
    }

    public static void removerNome(String nome) {
        boolean removido = listaDeNomes.removeIf(n -> n.equalsIgnoreCase(nome));
        if (removido) {
            System.out.println("Nome removido.");
        }
        else {
            System.out.println("Nome não existe.");
        }
    }

    public static void atualizarNome(String antigo, String editado) {
        int index = listaDeNomes.indexOf(antigo);
        if (index != -1) {
            listaDeNomes.set(index, editado);
            System.out.println("Nome atualizado.");
        }
        else {
            System.out.println("Nome não existe.");
        }
    }
}


