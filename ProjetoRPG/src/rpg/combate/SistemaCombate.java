package rpg.combate;

import rpg.personagens.Classe;

public class SistemaCombate {

    private Classe p1;
    private Classe p2;

    public SistemaCombate(Classe p1, Classe p2) {
        this.p1 = p1;
        this.p2 = p2;
    }

    public void iniciarCombate() {
        System.out.println("Combate iniciado entre " +
                           p1.getNome() + " e " + p2.getNome());

        // Decide quem começa com base na velocidade
        Classe primeiro;
        Classe segundo;

        if (p1.getVelocidade() >= p2.getVelocidade()) {
            primeiro = p1;
            segundo = p2;
        } else {
            primeiro = p2;
            segundo = p1;
        }

        int turno = 1;

        while (primeiro.estaVivo() && segundo.estaVivo()) {
            System.out.println("\n--- Turno " + turno + " ---");

            primeiro.atacar(segundo);

            if (!segundo.estaVivo()) {
                break;
            }

            segundo.atacar(primeiro);

            turno++;
        }

        if (primeiro.estaVivo()) {
            System.out.println("\n" + primeiro.getNome() + " venceu o combate!");
        } else {
            System.out.println("\n" + segundo.getNome() + " venceu o combate!");
        }
    }
}