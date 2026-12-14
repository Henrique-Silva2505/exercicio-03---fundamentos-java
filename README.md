# Cálculo da Área e Perímetro do Retângulo — Java

Este projeto oferece uma implementação mínima em **Java** para calcular a área de um retângulo a partir da base e da altura informadas pelo usuário no console. Como funcionalidade adicional ao exercício proposto, o programa também realiza o cálculo do **perímetro** do retângulo.

## Conceitos e Recursos Utilizados

- **[Java (`Scanner` e `Locale`)](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Scanner.html)** para leitura de dados via entrada padrão (`System.in`) com padrão decimal em ponto (`.`).
- **Inferência de tipo (`var`)** e tipo primitivo **`double`** para suportar números inteiros e decimais.
- **Operadores aritméticos (`*`, `+`)** e **precedência com parênteses** no cálculo do perímetro.
- Saída formatada com `System.out.printf` e fechamento do recurso com `scanner.close()`.

## Como funciona

O programa solicita o valor da base e da altura do retângulo, calcula a área (`área = base * altura`) e, como complemento, calcula também o perímetro (`perímetro = (base + altura) * 2`), exibindo ambos os resultados no console:

```java
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in).useLocale(Locale.US);

        System.out.println("Digite o valor da base de um retângulo:");
        var rectangleBase = scanner.nextDouble();

        System.out.println("Digite o valor da altura de um retângulo:");
        var rectangleHeight = scanner.nextDouble();

        var area = rectangleBase * rectangleHeight;
        var perimeter = (rectangleBase + rectangleHeight) * 2;

        System.out.printf("A área de um retângulo é igual a %s\n", area);
        System.out.printf("O perímetro de um retângulo é igual a %s\n", perimeter);

        scanner.close();
    }
}
