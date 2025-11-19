package personagens;

public abstract class Lutador {
    protected String nome;

    protected int vida;
    protected int vidaMax;

    protected int energia;
    protected int energiaMax;

    protected int forca;
    protected boolean defendendo;

    public Lutador(String nome, int forca, int vidaMax, int energiaMax) {
        this.nome = nome;

        this.vidaMax = vidaMax;
        this.vida = vidaMax; // começa com vida cheia

        this.energiaMax = energiaMax;
        this.energia = energiaMax; // começa com energia cheia

        this.forca = forca;
        this.defendendo = false;
    }

    // GETTERS CORRETOS
    public int getVidaMax() {
        return vidaMax;
    }

    public int getEnergiaMax() {
        return energiaMax;
    }

    public String getNome() {
        return nome;
    }

    public int getVida() {
        return vida;
    }

    public int getEnergia() {
        return energia;
    }

    // MÉTODO 1: atacar
    public void atacar(Lutador oponente) {
        if (!this.estaVivo()) {
            System.out.println(this.nome + " não pode atacar. Está derrotado!");
            return;
        }

        int dano = this.forca;

        if (oponente.defendendo) {
            dano /= 2;
        }

        oponente.vida -= dano;
        if (oponente.vida < 0) oponente.vida = 0;

        System.out.println(this.nome + " atacou " + oponente.nome + " causando " + dano + " de dano!");

        oponente.defendendo = false;
    }

    // MÉTODO 2: golpe especial
    public void especial(Lutador oponente) {
        int custoEnergia = 20;

        if (this.energia < custoEnergia) {
            System.out.println(this.nome + " tentou usar golpe especial, mas não tem energia suficiente!");
            return;
        }

        int dano = this.forca * 2;

        if (oponente.defendendo) {
            dano /= 2;
        }

        this.energia -= custoEnergia;

        oponente.vida -= dano;
        if (oponente.vida < 0) oponente.vida = 0;

        System.out.println(this.nome + " usou GOLPE ESPECIAL em " + oponente.nome + " causando " + dano + " de dano!");

        oponente.defendendo = false;
    }

    // MÉTODO 3: defender
    public void defender() {
        this.defendendo = true;

        this.energia += 10;
        if (this.energia > energiaMax) this.energia = energiaMax;

        System.out.println(this.nome + " está se defendendo! (+10 energia)");
    }

    // MÉTODO 4: mostrarStatus
    public void mostrarStatus() {
        System.out.println("----- STATUS -----");
        System.out.println("Nome: " + this.nome);
        System.out.println("Vida: " + this.vida + "/" + this.vidaMax);
        System.out.println("Energia: " + this.energia + "/" + this.energiaMax);
        System.out.println("Força: " + this.forca);
        System.out.println("------------------");
    }

    // MÉTODO 5: estáVivo
    public boolean estaVivo() {
        return this.vida > 0;
    }

    // Cada classe concreta implementa este método
    public abstract void caracteristicas();
}
