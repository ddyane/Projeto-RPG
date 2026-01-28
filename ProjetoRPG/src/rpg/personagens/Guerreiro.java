package rpg.personagens;

public class Guerreiro extends Classe {

    public Guerreiro(String nome) {
        super(nome, 100, 5); // HP máximo = 100, velocidade = 5
    }

    @Override
    public void atacar(Classe alvo) {
        int dano = 15;
        System.out.println(nome + " atacou " + alvo.getNome() +
                           " causando " + dano + " de dano.");
        alvo.receberDano(dano);
    }
}