package personagens;

public class Combatente extends Jogador {

    public Combatente(String nome) {
        super(nome, 120, 50, 100, 25);
    }

    @Override
    public void atacar() {
        System.out.println(nome + " realizou um ataque pesado!");
    }
}