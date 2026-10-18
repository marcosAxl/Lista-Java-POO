package lista4.Q4;

public class CartaoCredito extends Pagamento {

    private static final double TAXA = 0.02;

    @Override
    public void processar (double valor){
        double total = valor + valor * TAXA;
        System.out.printf("Cartão de crédito: R$ %.2f + taxa de 2%% = R$ %.2f%n", valor,total);
    }
}
