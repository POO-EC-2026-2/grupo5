# FOLIUM

Sistema de Registro de Coleta e Análises de Amostras para Diagnóstico Fitossanitário.

## Objetivo

O FOLIUM é uma aplicação desktop em Java (JavaFX) que registra e acompanha o ciclo de vida das amostras usadas no diagnóstico fitossanitário, desde a coleta em campo até a determinação final ou o descarte.

O sistema permite:

- Cadastrar amostras de folha e de solo, com dados de coleta como município, coordenadas, responsável, tipo de diagnóstico e destinação final.
- Controlar o fluxo da amostra pelas etapas de recebimento, processamento, extração, determinação e descarte, registrando o analista, as datas e os dados de cada etapa.
- Impedir etapas fora de ordem e datas incoerentes, por exemplo uma extração que começa antes do fim do processamento.
- Gerar um relatório com o status atual da amostra e o resumo de cada análise, que pode ser salvo em `.txt` (o analista também pode exportar todos de uma vez).
- Garantir a consistência dos dados por meio de testes automatizados com JUnit 5.

O projeto aplica conceitos de programação orientada a objetos, como abstração, herança, polimorfismo e encapsulamento.

## Perfis de usuário

| Perfil | Permissões |
|---|---|
| **Coletor** | Cadastra amostras, edita e exclui as suas enquanto estiverem como "Coletada e Enviada", acompanha o status e vê relatórios apenas das suas amostras. |
| **Analista** | Recebe e descarta amostras, registra processamento, extração e determinação, vê todos os relatórios e exporta todos em `.txt`. |

Usuários criados automaticamente na primeira execução:

| Login | Senha | Perfil |
|---|---|---|
| `coletor` | `1234` | Coletor |
| `analista` | `1234` | Analista |

O login não diferencia maiúsculas de minúsculas.

## Fluxo da amostra

```
Coletada e Enviada → Recebida → Processada → Extraída → Determinação Concluída
```

Uma amostra pode ser descartada em qualquer etapa, exceto depois de "Determinação Concluída" ou se já estiver descartada.

## Como executar

Requisitos: **JDK 17 ou superior** e **Maven**.

```
mvn javafx:run    # abre a aplicação
mvn test          # executa os testes automatizados
```

Os dados são gravados na pasta `dados/` (`amostras.dat` e `usuarios.dat`), criada automaticamente na primeira execução. Para começar do zero, apague essa pasta.

## Tecnologias

- Java 17
- JavaFX 21 (interface em FXML e CSS)
- Maven
- JUnit 5
- Persistência por serialização em arquivo

## Estrutura do projeto

```
src/main/java/com/folium/
├── App.java, Launcher.java   # inicialização
├── controller/               # controllers das telas
├── model/                    # Amostra, AmostraFolha, AmostraSolo, Analise,
│                             # Processamento, Extracao, Determinacao, Usuario, Perfil
├── repository/               # AmostraRepository e UsuarioRepository
└── util/                     # Sessao, Telas, Formularios, Status, Dados, ArmazenamentoArquivo
src/main/resources/com/folium/view/   # telas .fxml e folium.css
src/test/java/com/folium/             # testes do model e do repositório de usuários
```

## Documentação

- [Arquitetura](docs/architecture.md)
- [Casos de uso](docs/UML/casos-de-uso.md)
- [Plano de Testes](docs/QA/Plano%20de%20Testes.md)
- [Execução dos Testes](docs/QA/Execução%20dos%20Testes.md)
- [Testes Manuais](docs/QA/Testes%20Manuais%20feitos%20no%20programa.md)
- [Capturas de tela](docs/demonstracao-telas/)
- Relatórios individuais na pasta `Relatórios/`

## Participantes e Cargos

Líder (gerência de projeto e líder técnico): **Arthur D. Soares**<br>
Dev. Backend: **Hugo Lopes**<br>
Dev. Frontend: **Marcos Vinicius Ferreira de Santana**<br>
Engenheiro de QA/Testes: **Daniel de Alcântara Araújo**<br>
Arquiteto de Software (documentação): **Maikow de Oliveira Ohara**<br>
