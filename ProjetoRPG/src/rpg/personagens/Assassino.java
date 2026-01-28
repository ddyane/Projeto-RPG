package rpg.personagens;

public class Assassino extends Classe {

    public Assassino(String nome) {
        super(nome, 60, 10); // pouco HP, muito rápido
    }

    @Override
    public void atacar(Classe alvo) {
        int dano = 30;
        System.out.println(nome + " atacou furtivamente " + alvo.getNome() +
                           " causando " + dano + " de dano.");
        alvo.receberDano(dano);
    }
}