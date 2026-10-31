package lista5;

import java.util.List;

public class Q5 {
    public static void main(String[] args) {
        List<Imprimivel> documentos = List.of(
                new RelatorioFinanceiro(),
                new Contrato(),
                new RelatorioFinanceiro());

        System.out.println("--- Imprimindo todos os documentos ---");
        for (Imprimivel documento : documentos) {
            documento.imprimir();
        }

        System.out.println("\n--- Envio por e-mail (com instanceof) ---");
        for (Imprimivel documento : documentos) {
            if (documento instanceof EnviavelPorEmail enviavel) {
                enviavel.enviar("cliente@email.com");
            }
        }
    }
}

interface Imprimivel {
    void imprimir();
}

interface EnviavelPorEmail {
    void enviar(String email);
}

class RelatorioFinanceiro implements Imprimivel, EnviavelPorEmail {
    @Override
    public void imprimir() {
        System.out.println("Imprimindo relatorio financeiro...");
    }

    @Override
    public void enviar(String email) {
        System.out.println("Enviando relatorio financeiro para " + email);
    }
}

class Contrato implements Imprimivel {
    @Override
    public void imprimir() {
        System.out.println("Imprimindo contrato...");
    }
}
