package personagens;

public class Lutador_Pesado extends Lutador {

    public Lutador_Pesado(String nome) {
        // Pesado: muita força, pouca energia
        super(nome, 60, 30, 60);
        this.vida = 120; // mais vida que os outros
    }

    @Override
    public void atacar(Lutador oponente) {
        if (!this.estaVivo()) {
            System.out.println(this.nome + " não pode atacar. Está derrotado!");
            return;
        }

        int dano = this.forca;

        // 10% de chance de golpe atordoante
        if (Math.random() < 0.10) {
            dano *= 2;
            System.out.println(this.nome + " aplicou um GOLPE ATORDOANTE! (Dano dobrado)");
        }

        // Se o oponente está defendendo, reduz o dano
        if (oponente.defendendo) {
            dano /= 2;
        }

        oponente.vida -= dano;
        System.out.println(this.nome + " esmagou " + oponente.nome + " causando " + dano + " de dano!");

        oponente.defendendo = false;
    }

    @Override
    public void especial(Lutador oponente) {
        int custoEnergia = 30;

        if (this.energia < custoEnergia) {
            System.out.println(this.nome + " tentou usar o Golpe Brutal, mas não tem energia suficiente!");
            return;
        }

        this.energia -= custoEnergia;

        int dano = this.forca * 4;

        if (oponente.defendendo) {
            dano /= 2;
        }

        oponente.vida -= dano;
        System.out.println(this.nome + " usou GOLPE BRUTAL causando " + dano + " de dano!");

        oponente.defendendo = false;
    }

    @Override
    public void defender() {
        this.defendendo = true;
        this.energia += 5;

        System.out.println(this.nome + " assumiu postura de DEFESA PESADA! (+5 energia)");
        System.out.println("Parte do próximo dano será refletido! (avisar, mas sem implementar reflexão)");
    }

    @Override
    public void caracteristicas() {
        System.out.println("=== LUTADOR PESADO ===");
        System.out.println("Extremamente forte, resistente e com golpes devastadores.");
        System.out.println("Nome: " + this.nome);
        System.out.println("Vida: "    + this.vida);
        System.out.println("Energia: " + this.energia);
        System.out.println("Força: "   + this.forca);
        System.out.println("======================");
    }
}
