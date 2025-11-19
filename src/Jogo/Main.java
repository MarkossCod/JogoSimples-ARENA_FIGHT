package Jogo;

import java.util.Scanner;
import personagens.*;

// =====================
// 🎨 CORES ANSI
// =====================
class Cores {
    public static final String RESET = "\u001B[0m";
    public static final String VERMELHO = "\u001B[31m";
    public static final String VERDE = "\u001B[32m";
    public static final String AMARELO = "\u001B[33m";
    public static final String AZUL = "\u001B[34m";
    public static final String ROXO = "\u001B[35m";
    public static final String CIANO = "\u001B[36m";
}

// =====================
// 🎬 ANIMAÇÕES ASCII
// =====================
class Animacoes {

    public static void soco() {
        String[] frames = {
                "👊----->",
                " 👊---->",
                "  👊--->",
                "   👊-->",
                "    👊->",
                "     💥"
        };
        for (String f : frames) {
            System.out.print("\r" + Cores.VERMELHO + f + Cores.RESET);
            esperar(90);
        }
        System.out.println();
    }

    public static void chute() {
        String[] frames = {
                "🦵----->",
                " 🦵---->",
                "  🦵--->",
                "   🦵-->",
                "    🦵->",
                "     💢"
        };
        for (String f : frames) {
            System.out.print("\r" + Cores.AMARELO + f + Cores.RESET);
            esperar(90);
        }
        System.out.println();
    }

    public static void esperar(int ms) {
        try { Thread.sleep(ms); } catch (Exception ignored) {}
    }
}

public class Main {

    // =====================
    // 🔋 BARRA DE STATUS
    // =====================
    public static String barra(int atual, int max, String cor) {
        int total = 20;
        int preenchido = (int) (((double) atual / max) * total);
        StringBuilder bar = new StringBuilder("[");

        for (int i = 0; i < total; i++) {
            if (i < preenchido) bar.append(cor).append("█").append(Cores.RESET);
            else bar.append("░");
        }
        bar.append("]");
        return bar.toString();
    }

    // =====================
    // MAIN
    // =====================
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println(Cores.CIANO + "==============================" + Cores.RESET);
        System.out.println(Cores.ROXO + "      ARENA DOS GLADIADORES" + Cores.RESET);
        System.out.println(Cores.CIANO + "==============================" + Cores.RESET);

        System.out.println("Escolha o modo de jogo:");
        System.out.println("1 - Player vs Player");
        System.out.println("2 - Player vs Máquina");

        int opcao;
        try {
            System.out.print("Digite a opção: ");
            opcao = Integer.parseInt(sc.nextLine());
        } catch (Exception e) {
            System.out.println("Entrada inválida! Encerrando...");
            return;
        }

        Lutador p1, p2;

        System.out.println("\n--- JOGADOR 1 ---");
        p1 = escolherLutador(sc);

        switch (opcao) {
            case 1 -> {
                System.out.println("\n--- JOGADOR 2 ---");
                p2 = escolherLutador(sc);
            }
            case 2 -> {
                System.out.println("\nA máquina está escolhendo um lutador...");
                p2 = escolherLutadorMaquina();
            }
            default -> {
                System.out.println("Opção inválida! Saindo...");
                return;
            }
        }

        System.out.println("\n===== A LUTA VAI COMEÇAR! =====");
        combate(p1, p2, sc, opcao);
        sc.close();
    }

    public static Lutador escolherLutador(Scanner sc) {
        System.out.println("Escolha seu lutador:");
        System.out.println("1 - Lutador Leve");
        System.out.println("2 - Lutador Normal");
        System.out.println("3 - Lutador Pesado");

        int tipo;
        try {
            System.out.print("Opção: ");
            tipo = Integer.parseInt(sc.nextLine());
        } catch (Exception e) {
            System.out.println("Entrada inválida! Usando Lutador Normal.");
            tipo = 2;
        }

        System.out.print("Digite o nome do lutador: ");
        String nome = sc.nextLine();

        return switch (tipo) {
            case 1 -> new Lutador_Leve(nome);
            case 2 -> new Lutador_Normal(nome);
            case 3 -> new Lutador_Pesado(nome);
            default -> new Lutador_Normal(nome);
        };
    }

    public static Lutador escolherLutadorMaquina() {
        int escolha = (int) (Math.random() * 3) + 1;

        return switch (escolha) {
            case 1 -> {
                System.out.println("Máquina escolheu: Lutador Leve!");
                yield new Lutador_Leve("Máquina-Leve");
            }
            case 2 -> {
                System.out.println("Máquina escolheu: Lutador Normal!");
                yield new Lutador_Normal("Máquina-Normal");
            }
            case 3 -> {
                System.out.println("Máquina escolheu: Lutador Pesado!");
                yield new Lutador_Pesado("Máquina-Pesado");
            }
            default -> new Lutador_Normal("Máquina-Normal");
        };
    }

    // =====================
    // ⚔️ SISTEMA DE COMBATE
    // =====================
    public static void combate(Lutador p1, Lutador p2, Scanner sc, int modo) {
        int turno = 1;

        while (p1.estaVivo() && p2.estaVivo()) {

            System.out.println("\n===== TURNO " + turno + " =====");

            System.out.println(
                    Cores.AZUL + p1.getNome() + Cores.RESET +
                            " Vida: " + barra(p1.getVida(), p1.getVidaMax(), Cores.VERDE) +
                            " Energia: " + barra(p1.getEnergia(), p1.getEnergiaMax(), Cores.AMARELO)
            );

            System.out.println(
                    Cores.VERMELHO + p2.getNome() + Cores.RESET +
                            " Vida: " + barra(p2.getVida(), p2.getVidaMax(), Cores.VERDE) +
                            " Energia: " + barra(p2.getEnergia(), p2.getEnergiaMax(), Cores.AMARELO)
            );

            // Jogador 1
            System.out.println("\n--- Vez de " + p1.getNome() + " ---");
            realizarAcao(p1, p2, sc, false);

            if (!p2.estaVivo()) break;

            // Jogador 2 ou máquina
            System.out.println("\n--- Vez de " + p2.getNome() + " ---");

            realizarAcao(p2, p1, sc, modo != 1);

            turno++;
        }

        System.out.println("\n===== FIM DE JOGO =====");
        System.out.println(Cores.VERDE +
                (p1.estaVivo() ? p1.getNome() : p2.getNome()) +
                " venceu!" + Cores.RESET);
    }

    // =====================
    // 🎮 AÇÕES DO PERSONAGEM + ANIMAÇÕES
    // =====================
    public static void realizarAcao(Lutador atual, Lutador oponente, Scanner sc, boolean maquina) {

        int acao;

        if (!maquina) {
            System.out.println("Escolha uma ação:");
            System.out.println("1 - Atacar");
            System.out.println("2 - Especial");
            System.out.println("3 - Defender");

            try {
                System.out.print("Ação: ");
                acao = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Entrada inválida! Ação padrão: Atacar");
                acao = 1;
            }
        } else {
            acao = (int) (Math.random() * 3) + 1;
            System.out.println("A máquina escolheu: " + acao);
        }

        switch (acao) {
            case 1 -> {
                Animacoes.soco();
                atual.atacar(oponente);
            }
            case 2 -> {
                Animacoes.chute();
                atual.especial(oponente);
            }
            case 3 -> {
                atual.defender();
                System.out.println(Cores.AMARELO + atual.getNome() + " está defendendo!" + Cores.RESET);
            }
            default -> {
                System.out.println("Ação inválida! Atacando.");
                Animacoes.soco();
                atual.atacar(oponente);
            }
        }
    }
}
