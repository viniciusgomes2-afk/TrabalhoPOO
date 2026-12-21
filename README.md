# Mini RPG — Programação Orientada a Objetos

Este projeto foi desenvolvido em Java para a disciplina de Programação Orientada a Objetos. A ideia foi criar um RPG simples pelo terminal.
## Sobre o jogo

O jogador pode criar personagens de três classes diferentes: Guerreiro, Mago e Arqueiro. Cada uma possui uma característica própria que influencia durante as batalhas.

Além disso, é possível gerenciar os personagens cadastrados e colocar dois deles para lutar em um combate por turnos.

## Classes

- **Guerreiro:** possui armadura, que diminui o dano recebido.
- **Mago:** utiliza mana para realizar ataques mais fortes.
- **Arqueiro:** tem chance de acertar um ataque crítico e causar o dobro de dano.

## O que é possível fazer?

- Criar personagens.
- Ver todos os personagens cadastrados.
- Procurar um personagem pelo nome.
- Editar nome, vida e dano.
- Excluir personagens.
- Escolher dois personagens para uma batalha.
- Atacar ou fugir durante o combate. (desenvolvimento inicial)

## Conceitos de POO

Durante o desenvolvimento, foram utilizados alguns dos principais conceitos de Programação Orientada a Objetos:

- **Classes e objetos:** utilizados para representar os personagens e as demais partes do jogo.
- **Encapsulamento:** os atributos das classes são privados e acessados por métodos.
- **Herança:** Guerreiro, Mago e Arqueiro herdam características da classe Personagem.
- **Abstração:** Personagem é uma classe abstrata, que serve como base para as outras classes.
- **Polimorfismo:** cada personagem possui sua própria implementação do método de ataque.
- **Coleções:** foi utilizado ArrayList para armazenar os personagens.

## Organização dos arquivos

Os arquivos do projeto estão organizados da seguinte forma:

MiniRPG-POO/
│
├── src/
│   ├── Main.java
│   │
│   ├── personagens/
│   │   ├── Personagem.java
│   │   ├── Guerreiro.java
│   │   ├── Mago.java
│   │   └── Arqueiro.java
│   │
│   ├── interfaces/
│   │   └── Atacavel.java
│   │
│   └── jogo/
│       ├── Arena.java
│       └── Batalha.java
│
├── README.md

## Diagrama de classes

O diagrama abaixo representa as classes e os relacionamentos presentes na implementação atual do projeto.

```mermaid
classDiagram
    class Personagem {
        <<abstract>>
        -String nome
        -int vida
        -int dano
        -int vidaMaxima
        +Personagem(String nome, int vida, int dano)
        +atacar(Personagem alvo)* void
        +receberDano(int danoRecebido) void
        +restaurar() void
        +estaVivo() boolean
        +getNome() String
        +getDano() int
        +getVida() int
        +getVidaMaxima() int
        +toString() String
        +setNome(String nome) void
        +setVida(int vida) void
        +setDano(int dano) void
        +setVidaMaxima(int vidaMaxima) void
    }

    class Guerreiro {
        -int armadura
        +Guerreiro(String nome, int vida, int dano, int armadura)
        -limitar(int valor)$ int
        +atacar(Personagem alvo) void
        +receberDano(int danoRecebido) void
        +setArmadura(int armadura) void
        +toString() String
    }

    class Mago {
        -int mana
        -int manaInicial
        +Mago(String nome, int vida, int dano, int mana)
        +atacar(Personagem alvo) void
        +restaurar() void
        +setMana(int mana) void
        +toString() String
    }

    class Arqueiro {
        -int chanceCritico
        -Random sorteio
        +Arqueiro(String nome, int vida, int dano, int chanceCritico)
        -limitar(int valor)$ int
        +atacar(Personagem alvo) void
        +toString() String
        +setChanceCritico(int chanceCritico) void
    }

    class Arena {
        -ArrayList~Personagem~ listaPersonagens
        +cadastrarPersonagem(Personagem personagem) void
        +quantidade() int
        +listarPersonagens() void
        +excluirPersonagem(int numeroId) void
        +buscarPorNome(String nome) Personagem
        +editarPersonagem(int id, String novoNome, int novaVida, int novoDano) void
    }

    class Batalha {
        -Personagem atacante
        -Personagem defensor
        +Batalha(Personagem jogador1, Personagem jogador2)
        +executar(Scanner sc) void
        -lerEscolha(Scanner sc) int
    }

    Personagem <|-- Guerreiro
    Personagem <|-- Mago
    Personagem <|-- Arqueiro
    Arena "1" o-- "0..*" Personagem : administra
    Batalha "1" --> "1" Personagem : atacante
    Batalha "1" --> "1" Personagem : defensor
```

## Autor

Projeto desenvolvido para a disciplina de Programação Orientada a Objetos.
