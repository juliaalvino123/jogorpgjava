package personagens;

public class Especialista extends Jogador {

    public Especialista(String nome) {
        super(nome, 90, 80, 100, 15);
    }

    @Override
    public void atacar() {
        System.out.println(nome + " utilizou um ataque estratégico!");
    }
}