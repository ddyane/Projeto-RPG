package rpg.personagens;

public class Curandeiro extends Classe {

    public Curandeiro(String nome) {
        super(nome, 80, 6);
    }

    @Override
    public void atacar(Classe alvo) {
        int dano = 10;
        System.out.println(nome + " atacou " + alvo.getNome() +
                           " causando " + dano + " de dano.");
        alvo.receberDano(dano);
    }

    public void curar() {
        int cura = 20;
        hpAtual += cura;
        if (hpAtual > hpMax) {
            hpAtual = hpMax;
        }
        System.out.println(nome + " se curou em " + cura + " de HP.");
    }
}