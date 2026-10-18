package lista4.Q5;

public class Guerreiro extends Personagem {

    public Guerreiro(String nome) {
        super(nome, 120);
    }

    @Override
    public int atacar() {
        System.out.println(getNome() + " (Guerreiro) golpeia com a Espada Da Joaquim Alves!");
        return 20;
    }
}