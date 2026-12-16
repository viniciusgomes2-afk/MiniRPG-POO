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
- **Interface:** a interface Atacavel define o método de ataque.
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

Diagrama UML

O diagrama abaixo mostra como as classes do projeto estão relacionadas.
<img width="2744" height="2452" alt="image" src="https://github.com/user-attachments/assets/51e7c9ef-bfa1-40e1-9dd1-b9b964ddbeff" />

## Autor

Projeto desenvolvido para a disciplina de Programação Orientada a Objetos.
