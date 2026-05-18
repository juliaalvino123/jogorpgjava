package entidades;

public abstract class Entidade {

    protected String nome;
    protected int vida;
    protected int danoMental;

    public Entidade(String nome, int vida, int danoMental) {
        this.nome = nome;
        this.vida = vida;
        this.danoMental = danoMental;
    }
    public int getVida() {
        return vida;
    }

    public int getDanoMental() {
        return danoMental;
    }

    public void receberDano(int valor) {

        vida -= valor;

        if (vida < 0) {
            vida = 0;
        }
    }
    public abstract void atacar();
}