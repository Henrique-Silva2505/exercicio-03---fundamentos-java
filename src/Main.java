/*
Exercício 03 - Escreva um código que receba a base e a altura de um retangulo
calcule sua área e exiba na tela
Formula: área = base * altura
 */
import java.util.Locale;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        var scanner = new Scanner(System.in).useLocale(Locale.US);

        System.out.println("Digite o valor da base de um retângulo:");
        var rectangleBase = scanner.nextDouble();

        System.out.println("Digite o valor da altura de um retângulo:");
        var rectangleHeight = scanner.nextDouble();

        var area = rectangleBase * rectangleHeight;
        var perimeter = (rectangleBase + rectangleHeight) * 2;
        System.out.printf("A área de um retângulo é igual a %s\n", area);
        System.out.printf("O perimetro de um retângulo é igual a %s\n", perimeter);
        scanner.close();
    }
}
