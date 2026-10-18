package lista4.Q5;

import java.util.Random;

public class Arqueiro extends Personagem {

    private Random random = new Random();

    public Arqueiro(String nome) {
        super(nome, 90);
    }

    @Override
    public int atacar() {
        int dano = 0;
        for (int i = 1; i <= 2; i++) {
            int flecha = 10;
            if (random.nextInt(100) < 30) {
                flecha *= 2;
                System.out.println(getNome() + " (Arqueiro) acerta a flecha sodboa" + i + " em cheio! (crítico)");
            } else {
                System.out.println(getNome() + " (Arqueiro) dispara a flecha desenrolo" + i + ".");
            }
            dano += flecha;
        }
        return dano;
    }
}