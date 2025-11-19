package personagens;

public class Lutador_Leve extends Lutador {

    public Lutador_Leve(String nome) {
        super(nome, 15, 90, 120);
        /*
         * Características próprias:
         * - Energia inicial maior (120)
         * - Força menor (15)
         * - Vida levemente menor (90)
         */
        this.vida = 90;
    }

    @Override
    public void atacar(Lutador oponente) {
        if (!this.estaVivo()) {
            System.out.println(this.nome + " não pode atacar. Está derrotado!");
            return;
        }

        int dano = this.forca;

        // bônus de velocidade — 20% de chance de ataque duplo
        if (Math.random() < 0.20) {
            System.out.println(this.nome + " executou ATAQUE DUPLO graças à sua agilidade!");
            dano *= 2;
        }

        if (oponente.defendendo) {
            dano /= 2;
        }

        oponente.vida -= dano;
        System.out.println(this.nome + " atacou " + oponente.nome + " causando " + dano + " de dano!");
        oponente.defendendo = false;
    }

    @Override
    public void defender() {
        this.defendendo = true;

        // Lutador leve ganha mais energia ao defender
        this.energia += 15;

        System.out.println(this.nome + " usou defesa ágil! (+15 energia)");
    }

    @Override
    public void caracteristicas() {
        System.out.println("=== LUTADOR LEVE ===");
        System.out.println("Alta velocidade, dano baixo, defesa eficiente.");
        System.out.println("Nome: " + this.nome);
        System.out.println("Vida: " + this.vida);
        System.out.println("Energia: " + this.energia);
        System.out.println("Força: " + this.forca);
        System.out.println("====================");
    }
}
