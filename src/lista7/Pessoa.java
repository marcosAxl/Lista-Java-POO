package lista7;

public class Pessoa {
    private int idade;

    public Pessoa(int idade) throws IdadeInvalidaException {
        if (idade < 0 || idade > 150) {
            throw new IdadeInvalidaException("Idade inválida: " + idade);
        }
        this.idade = idade;
    }

    public int getIdade() {
        return idade;
    }
}