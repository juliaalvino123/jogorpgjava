package missoes;

public class Missao {

    private String nome;
    private String descricao;
    private boolean concluida;

    public Missao(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
        this.concluida = false;
    }

    public void concluirMissao() {
        concluida = true;
        System.out.println("Missão concluída!");
    }

    public void mostrarMissao() {
        System.out.println(nome);
        System.out.println(descricao);
    }
}