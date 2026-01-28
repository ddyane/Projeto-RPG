package rpg.personagens;

public class Mago extends Classe {

    public Mago(String nome) {
        super(nome, 70, 7); // HP menor, velocidade maior
    }

    @Override
    public void atacar(Classe alvo) {
        int dano = 25;
        System.out.println(nome + " lançou magia em " + alvo.getNome() +
                           " causando " + dano + " de dano.");
        alvo.receberDano(dano);
    }
}