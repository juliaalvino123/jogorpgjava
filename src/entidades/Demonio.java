package entidades;

public class Demonio extends Entidade {

    public Demonio() {
        super("Demonio", 100, 20);
    }

    @Override
    public void atacar() {
        System.out.println("O Athila invade sua mente...");
    }
}