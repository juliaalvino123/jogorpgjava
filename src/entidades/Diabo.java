package entidades;

public class Diabo extends Entidade {

    public Diabo() {
        super("Diabo", 120, 10);
    }

    @Override
    public void atacar() {
        System.out.println("O Bruno lopes atacou violentamente!");
    }
}