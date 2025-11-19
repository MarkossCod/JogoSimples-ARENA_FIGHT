# 🎮 Sistema de Gerenciamento de Combate – FightTech Dynamics

[![Java](https://img.shields.io/badge/Linguagem-Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.java.com/)
[![POO](https://img.shields.io/badge/Conceitos-POO-0077B6?style=for-the-badge)](https://pt.wikipedia.org/wiki/Programa%C3%A7%C3%A3o_orientada_a_objetos)
[![IDE](https://img.shields.io/badge/IDE-IntelliJ%20IDEA-000000?style=for-the-badge&logo=intellij-idea&logoColor=white)](https://www.jetbrains.com/idea/)

## 📝 Descrição do Projeto

Este projeto é um sistema demonstrativo desenvolvido para a **FightTech Dynamics**, focado na aplicação prática de **Programação Orientada a Objetos (POO)** utilizando a linguagem Java. O objetivo principal é criar um protótipo de sistema de gerenciamento de combate para um jogo de luta.

O sistema modela a interação entre diferentes tipos de lutadores (leve, médio e pesado) em um ambiente de combate por turnos, demonstrando conceitos fundamentais de POO como **Herança**, **Abstração** e **Polimorfismo** para garantir uma lógica de jogo clara, escalável e adequada para futuras expansões do protótipo.

---

## 🎯 Objetivo

* Desenvolver um modelo de classes robusto para a criação de diferentes tipos de lutadores.
* Implementar um sistema de turnos para simular o combate de forma automatizada e consistente.
* Utilizar Polimorfismo para que ações como `atacar` e `defender` tenham resultados específicos e diferentes para cada tipo de lutador.
* Exibir o status de combate em tempo real e determinar o vencedor automaticamente.

---

## ⚙️ Tecnologias e Conceitos

| Categoria | Tecnologia / Conceito | Descrição |
| :--- | :--- | :--- |
| **Linguagem** | Java | Linguagem principal de desenvolvimento. |
| **Paradigmas** | Programação Orientada a Objetos (POO) | Base do projeto, com foco em Herança, Abstração, Encapsulamento e Polimorfismo. |
| **IDE** | IntelliJ IDEA | Utilizada para desenvolvimento e testes. |

---

## ⚔️ Funcionalidades Principais

* **👤 Cadastro de Personagem:** Permite registrar novos lutadores (leve, médio, pesado) com atributos base (Vida, Força, Energia).
* **🥊 Simulação de Combate:** Gerencia a sequência de turnos, o uso de ações (ataque normal, golpe especial, defesa) e o cálculo dinâmico de dano.
* **📜 Listagem de Status:** Exibe os atributos atuais dos personagens e o estado do combate em tempo real.
* **🏆 Determinação do Vencedor:** Finaliza a batalha de forma automatizada quando a vida de um dos lutadores chega a zero.

---

## 📂 Estrutura do Código

A arquitetura do projeto é baseada em classes POO para modelar os elementos do jogo:

* `Lutador.java`: Classe **abstrata** que define a base de todos os personagens e seus atributos comuns.
* `LutadorLeve.java`, `LutadorMedio.java`, `LutadorPesado.java`: Classes **concretas** que herdam de `Lutador.java` e implementam (polimorfismo) a lógica específica de combate.
* `Combate.java`: Classe responsável por gerenciar a simulação de turnos e o estado da batalha.
* `Main.java`: Ponto de entrada do sistema para execução e testes.

---

## 🚀 Como Executar o Projeto

Para rodar este projeto em sua máquina local, siga os passos abaixo:

1.  **Pré-requisitos:** Certifique-se de ter o **Java Development Kit (JDK)** instalado.
2.  **Clonar o Repositório:** Abra o terminal na pasta desejada e execute:
    ```bash
    git clone [https://github.com/HarkossStudios/JogoSamples-ARENA_FIGHT.git](https://github.com/HarkossStudios/JogoSamples-ARENA_FIGHT.git)
    ```
    *(**Nota:** Use o URL exato do seu repositório)*
3.  **Abrir na IDE:** Abra o **IntelliJ IDEA** e importe a pasta clonada como um projeto Maven/Gradle (se for o caso) ou projeto Java simples.
4.  **Executar:** Localize a classe `Main.java` e execute-a para iniciar a aplicação via terminal.

---

## 🎓 Orientação

Projeto desenvolvido sob a orientação do **Prof. Marcell Philippe no SENAI – CTTI**, como atividade prática do curso de Programação de Aplicativos.
