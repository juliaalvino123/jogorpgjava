package personagens;

public abstract class Personagem {

    protected String nome;
    protected int vida;
    protected int energia;
    protected int sanidade;
    protected int dano;

    public Personagem(String nome, int vida, int energia, int sanidade, int dano) {
        this.nome = nome;
        this.vida = vida;
        this.energia = energia;
        this.sanidade = sanidade;
        this.dano = dano;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public int getEnergia() {
        return energia;
    }

    public void setEnergia(int energia) {
        this.energia = energia;
    }

    public int getSanidade() {
        return sanidade;
    }

    public void setSanidade(int sanidade) {
        this.sanidade = sanidade;
    }

    public int getDano() {
        return dano;
    }

    public void setDano(int dano) {
        this.dano = dano;
    }

    public abstract void atacar();

    public void defender() {
        System.out.println(nome + " entrou em posição defensiva.");
    }

    public void receberDano(int valor) {
        vida -= valor;

        if (vida < 0) {
            vida = 0;
        }
    }

    public void mostrarStatus() {
        System.out.println("Nome: " + nome);
        System.out.println("Vida: " + vida);
        System.out.println("Energia: " + energia);
        System.out.println("Sanidade: " + sanidade);
    }
}