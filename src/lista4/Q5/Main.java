package lista4.Q5;

public class Main {

    public static void main(String[] args) {
        Personagem[] personagens = {
                new Guerreiro("Laerte"),
                new Mago("Odalves"),
                new Arqueiro("Brayan")
        };

        System.out.println("=== Início do turno ===");

        for (int i = 0; i < personagens.length; i++) {
            Personagem atacante = personagens[i];
            Personagem alvo = personagens[(i + 1) % personagens.length];

            if (!atacante.estaVivo() || !alvo.estaVivo()) {
                continue;
            }

            int dano = atacante.atacar(); // polimorfismo: cada classe ataca do seu jeito
            alvo.receberDano(dano);
            System.out.println("-> " + alvo.getNome() + " sofre " + dano
                    + " de dano e fica com " + alvo.getVida() + " de vida.");
            System.out.println();
        }

        System.out.println("=== Fim do turno ===");
        for (Personagem p : personagens) {
            System.out.println(p.getNome() + ": " + p.getVida() + " de vida");
        }
    }
}