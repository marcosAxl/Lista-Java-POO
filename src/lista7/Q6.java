package lista7;

public class Q6 {
    static void metodoBaixoNivel() {
        int[] v = new int[2];
        v[5] = 1;
    }

    static void metodoAltoNivel() throws Exception {
        try {
            metodoBaixoNivel();
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new Exception("Falha ao processar os dados", e);
        }
    }

    public static void main(String[] args) {
        try {
            metodoAltoNivel();
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
            Throwable causa = e.getCause();
            System.out.println("Causa: " + causa);
        }
    }
}
