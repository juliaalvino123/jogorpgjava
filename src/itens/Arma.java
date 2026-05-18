package itens;

public class Arma extends Item {

    private int danoExtra;

    public Arma(String nome, int danoExtra) {
        super(nome);
        this.danoExtra = danoExtra;
    }

    @Override
    public void usar() {
        System.out.println("Arma equipada: " + nome);
    }
}