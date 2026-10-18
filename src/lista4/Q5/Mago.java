package lista4.Q5;

public class Mago extends Personagem {

    private int mana = 30;

    public Mago(String nome) {
        super(nome, 80);
    }

    @Override
    public int atacar() {
        if (mana >= 10) {
            mana -= 10;
            System.out.println(getNome() + " (Mago) lança uma alvará de fogo! Mana restante: " + mana);
            return 30;
        }
        System.out.println(getNome() + " (Mago) está sem mana e bate com o cajado da justiça.");
        return 5;
    }
}