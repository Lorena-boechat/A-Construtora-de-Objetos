
import java.util.Scanner;

public class Calculadora {

    private Double lado;
    private Double base;
    private Double raio;
    private Integer opcao;

    public void menu() {
        System.out.println("1 - Calcular Área do Quadrado");
        System.out.println("2 - Calcular Área do Retângulo");
        System.out.println("3 - Calcular Área do Círculo");
        System.out.println("4 - Sair");
    }

    public void executar() {
        Scanner s = new Scanner(System.in);
        opcao = s.nextInt();

        switch (opcao) {
            case 1:
                System.out.println("Digite o valor do lado do quadrado: ");
                lado = s.nextDouble();
                System.out.println("A área do quadrado é: " + lado * lado);
                break;

            case 2:
                System.out.println("Digite o valor do lado do retângulo: ");
                lado = s.nextDouble();
                System.out.println("Digite o valor da base do retângulo: ");
                base = s.nextDouble();
                System.out.println("A área do retângulo é: " + lado * base);
                break;

            case 3:
                System.out.println("Digite o valor do raio do círculo: ");
                raio = s.nextDouble();
                System.out.println("A área do círculo é: " + 3.14 * (raio * raio));
                break;

            case 4:
                System.out.println("Programa encerrado");
                break;
            default:
                System.out.println("Escolha uma opção válida");
        }
    }
}
