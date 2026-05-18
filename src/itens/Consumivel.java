package itens;

public class Consumivel extends Item {

    private int cura;

    public Consumivel(String nome, int cura) {
        super(nome);
        this.cura = cura;
    }

    @Override
    public void usar() {
        System.out.println(nome + " foi utilizado.");
    }
}