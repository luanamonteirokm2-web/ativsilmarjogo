public class Personagem {

    protected String nome;
    protected int nivel;

    private int vida;

    public Personagem(String nome, int nivel, int vida) {

        this.nome = nome;
        this.nivel = nivel;
        this.vida = vida;
    }

    public void mostrarStatus() {

        System.out.println("Nome: " + nome);
        System.out.println("Nível: " + nivel);
        System.out.println("Vida: " + vida);
    }

    public void atacar() {

        System.out.println(nome + " atacou!");
    }

    public void sofrerDano(int valor) {

        vida -= valor;

        if (vida < 0) {
            vida = 0;
        }

        System.out.println(nome + " sofreu dano!");
    }

    public void recuperarVida(int valor) {

        vida += valor;

        System.out.println(nome + " recuperou vida!");
    }

    public int getVida() {

        return vida;
    }
}