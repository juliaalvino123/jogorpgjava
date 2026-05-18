package personagens;

public class Ocultista extends Jogador {

    public Ocultista(String nome) {
        super(nome, 80, 120, 100, 30);
    }

    @Override
    public void atacar() {
        System.out.println(nome + " lançou um ritual paranormal!");
    }
}