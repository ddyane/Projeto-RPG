package rpg.personagens;

public abstract class Classe {

    protected String nome;
    protected int hpAtual;
    protected int hpMax;
    protected int velocidade;

    public Classe(String nome, int hpMax, int velocidade) {
        this.nome = nome;
        this.hpMax = hpMax;
        this.hpAtual = hpMax;
        this.velocidade = velocidade;
    }

    public String getNome() {
        return nome;
    }

    public int getVelocidade() {
        return velocidade;
    }

    public boolean estaVivo() {
        return hpAtual > 0;
    }

    public void receberDano(int dano) {
        hpAtual -= dano;
        if (hpAtual < 0) {
            hpAtual = 0;
        }
    }

    public void mostrarStatus() {
        System.out.println(nome + " tem " + hpAtual + " de HP.");
    }

    // Método que TODA classe filha é obrigada a implementar
    public abstract void atacar(Classe alvo);
}