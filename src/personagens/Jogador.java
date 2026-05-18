package personagens;

import sistema.Inventario;

public class Jogador extends Personagem {

    private Inventario inventario;

    public Jogador(String nome, int vida, int energia, int sanidade, int dano) {
        super(nome, vida, energia, sanidade, dano);
        inventario = new Inventario();
    }

    @Override
    public void atacar() {
        System.out.println(nome + " atacou o inimigo!");
    }

    public Inventario getInventario() {
        return inventario;
    }
}