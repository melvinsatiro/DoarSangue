import java.util.Scanner;

public class DoacaoSangue {
    public static void main(String[] args) {
        System.out.println("Digite a idade do doador: ");
        Scanner scanner = new Scanner(System.in);

        int idade = scanner.nextInt();

        if(idade >= 18 || idade <= 65) {
            System.out.println("Digite o peso do doador (em kg):");
            int peso = scanner.nextInt();

            if(peso >= 55){
                System.out.println("O doador é compatível");
            }else {
                System.out.println("Motivo: Deve ter mais de 55 kg.");
            }
        }else {
            System.out.println("Motivo: Deve ter entre 18 e 65 anos.");
        }
        scanner.close();
    }
}
