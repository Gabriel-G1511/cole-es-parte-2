import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Collections {

    static List<String> masculino = new ArrayList<>();
    static List<String> feminino = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            questionamento(sc);

            System.out.println("Quer Adicionar mais alguem? (S/N)");
            String opcao = sc.nextLine();
            if (opcao.equalsIgnoreCase("n")) break;
        }

        lista();
        sc.close();
    }

    public static void questionamento(Scanner sc) {

        System.out.println("Digite o Nome:");
        String nome = sc.nextLine();

        String sexo;

        while (true) {
            System.out.println("Digite seu genero M (masculino) ou F (feminino):");
            sexo = sc.nextLine();

            if (sexo.equalsIgnoreCase("m") || sexo.equalsIgnoreCase("f")) break;

            System.out.println("Entrada inválida, por favor utilize apenas M ou F");
        }

        if (sexo.equalsIgnoreCase("m")) {
            masculino.add(nome);
        } else {
            feminino.add(nome);
        }
    }

    public static void lista() {
        System.out.println("*****  *****  Masculino  *****  *****");
        System.out.println(masculino);
        System.out.println("*****  *****  Feminino  *****  *****");
        System.out.println(feminino);
    }
}
