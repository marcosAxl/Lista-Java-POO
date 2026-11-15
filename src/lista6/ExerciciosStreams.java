package lista6;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class ExerciciosStreams {
    public static void main(String[] args) {

        List<Integer> numeros = Arrays.asList(5, -3, 8, -1, 0, 12, -7);
        List<Integer> positivos = numeros.stream()
                .filter(n -> n >= 0)
                .collect(Collectors.toList());
        System.out.println("Sem negativos: " + positivos);



        List<String> palavras = List.of("Pedra", "Java", "Papel", "pato", "Tesoura", "Python");
        System.out.println("Iniciam com P:");
        palavras.stream()
                .filter(s -> s.startsWith("P"))
                .forEach(System.out::println);

        String paragrafo = "Java é uma linguagem poderosa. Java é usada em muitos sistemas, "
                + "e muitos desenvolvedores gostam de Java.";

        Set<String> unicas = Arrays.stream(paragrafo.toLowerCase().split("\\W+"))
                .filter(p -> !p.isBlank())
                .collect(Collectors.toSet());

        System.out.println("Palavras únicas: " + unicas);
    }
}