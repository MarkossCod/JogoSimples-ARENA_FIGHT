package personagens;

public class Lutador_Normal extends Lutador {

    public Lutador_Normal(String nome) {
        // Valores equilibrados — força, vidaMax, energiaMax
        super(nome, 20, 110, 100);
        this.vida = 100;
    }

    @Override
    public void atacar(Lutador oponente) {
        if (!this.estaVivo()) {
            System.out.println(this.nome + " não pode atacar. Está derrotado!");
            return;
        }

        int dano = this.forca;

        // 15% chance de crítico
        if (Math.random() < 0.15) {
            dano *= 1.5;
            System.out.println(this.nome + " realizou um GOLPE CRÍTICO!");
        }

        if (oponente.defendendo) {
            dano /= 2;
        }

        oponente.vida -= dano;
        System.out.println(this.nome + " atacou " + oponente.nome + " causando " + dano + " de dano!");
        oponente.defendendo = false;
    }

    @Override
    public void especial(Lutador oponente) {
        int custoEnergia = 25;

        if (this.energia < custoEnergia) {
            System.out.println(this.nome + " tentou usar golpe especial, mas não tem energia suficiente!");
            return;
        }

        int dano = this.forca * 3;

        if (oponente.defendendo) {
            dano /= 2;
        }

        this.energia -= custoEnergia;
        oponente.vida -= dano;

        System.out.println(this.nome + " usou GOLPE ESPECIAL EQUILIBRADO causando " + dano + " de dano!");
        oponente.defendendo = false;
    }

    @Override
    public void defender() {
        this.defendendo = true;
        this.energia += 10;

        System.out.println(this.nome + " assumiu postura defensiva sólida! (+10 energia)");
    }

    @Override
    public void caracteristicas() {
        System.out.println("=== LUTADOR MÉDIO ===");
        System.out.println("Estilo equilibrado, dano moderado e defesa consistente.");
        System.out.println("Nome: " + this.nome);
        System.out.println("Vida: " + this.vida);
        System.out.println("Energia: " + this.energia);
        System.out.println("Força: " + this.forca);
        System.out.println("====================");
    }
}
