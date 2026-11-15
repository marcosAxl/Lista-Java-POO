package lista6;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Navegador {
    private final Deque<String> historico = new ArrayDeque<>();

    public void visitar(String titulo) {
        historico.push(titulo);
        System.out.println("Página atual: " + titulo);
    }

    public void voltar() {
        if (historico.size() <= 1) {
            System.out.println("Não há página anterior.");
            return;
        }
        historico.pop();
        System.out.println("Voltou para: " + historico.peek());
    }

    public void paginaAtual() {
        System.out.println(historico.isEmpty()
                ? "Nenhuma página aberta."
                : "Página atual: " + historico.peek());
    }

    public static void main(String[] args) {
        Navegador nav = new Navegador();
        Scanner sc = new Scanner(System.in);
        String entrada;

        System.out.println("Comandos: [título da página] | voltar | atual | sair");
        while (true) {
            System.out.print("> ");
            entrada = sc.nextLine().trim();

            if (entrada.equalsIgnoreCase("sair")) break;
            else if (entrada.equalsIgnoreCase("voltar")) nav.voltar();
            else if (entrada.equalsIgnoreCase("atual")) nav.paginaAtual();
            else if (!entrada.isEmpty()) nav.visitar(entrada);
        }
        sc.close();
    }
}