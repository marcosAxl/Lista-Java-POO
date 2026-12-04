package lista7;

public class MainQ5 {
    public static void main(String[] args) {
        try {
            Pessoa p = new Pessoa(200);
        } catch (IdadeInvalidaException e) {
            System.out.println(e.getMessage());
        }
    }
}