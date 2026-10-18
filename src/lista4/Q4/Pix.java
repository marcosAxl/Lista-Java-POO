package lista4.Q4;

public class Pix extends Pagamento {

    private static final double DESCONTO = 0.05;

    @Override
    public void processar(double valor) {
        double total = valor - valor * DESCONTO;
        System.out.printf("Pix: R$ %.2f - desconto de 5%% = R$ %.2f%n", valor, total);
    }
}