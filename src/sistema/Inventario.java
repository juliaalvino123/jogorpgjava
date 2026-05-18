package sistema;

import itens.Item;
import java.util.ArrayList;

public class Inventario {

    private ArrayList<Item> itens;

    public Inventario() {
        itens = new ArrayList<>();
    }

    public void adicionarItem(Item item) {
        itens.add(item);
    }

    public void listarItens() {

        for (Item item : itens) {
            System.out.println("- " + item.getNome());
        }
    }
}