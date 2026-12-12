# Arquitetura do Projeto — FOLIUM

## 1. Visão Geral

O FOLIUM é uma aplicação desktop em Java com interface JavaFX para registrar e acompanhar o ciclo de vida de amostras de diagnóstico fitossanitário (folha e solo), da coleta em campo até o descarte ou a determinação final.

Há dois perfis de usuário, cada um com seu menu:

| Perfil | O que faz |
|---|---|
| **Coletor** | Cadastra amostras, edita e exclui as suas enquanto ainda não foram recebidas, acompanha o status e vê relatórios só das suas amostras. |
| **Analista** | Recebe amostras, registra processamento, extração e determinação, descarta amostras, vê todos os relatórios e exporta todos em `.txt`. |


## 2. Stack Principal

| Item | Tecnologia |
|---|---|
| Linguagem | Java 17 |
| Interface | JavaFX 21.0.2 (`javafx-controls` e `javafx-fxml`), telas em FXML e estilo em CSS |
| Build | Maven (`pom.xml`) |
| Persistência | Serialização Java (`ObjectOutputStream`) em arquivos `.dat` |
| Segurança de senha | Hash SHA-256 (`MessageDigest`) |
| Testes | JUnit 5.10.2 (classes terminadas em `Teste`) |


A classe `Launcher` apenas chama `App.main` e existe para permitir empacotar a aplicação em um JAR executável fora do Maven.

## 3. Estrutura de Pastas

```
grupo5/
├── pom.xml
├── README.md
├── Relatórios/                      # relatórios individuais dos integrantes
├── docs/
│   ├── architecture.md             # este documento
│   ├── UML/casos-de-uso.md          # casos de uso
│   ├── demonstracao-telas/          # capturas de tela da aplicação
│   └── QA/                          # Plano de Testes, Execução dos Testes e Testes Manuais feitos no programa criada em tempo de execução
│                                    
├── dados/                           
│   ├── amostras.dat
│   └── usuarios.dat
└── src/
    ├── main/
    │   ├── java/com/folium/
    │   │   ├── App.java             # inicia o JavaFX e abre o Login
    │   │   ├── Launcher.java        # ponto de entrada para JAR
    │   │   ├── controller/          # um controller por tela FXML
    │   │   ├── model/               # classes de domínio e regras de negócio
    │   │   ├── repository/          # CRUD + persistência em arquivo
    │   │   └── util/                # apoio: sessão, telas, formulários, status
    │   └── resources/com/folium/view/
    │       ├── *.fxml               # telas
    │       └── folium.css           # estilo único da aplicação
    └── test/java/com/folium/
        ├── model/                   # testes das classes de domínio
        └── repository/              # testes do repositório de usuários
```

## 4. Camadas e Responsabilidades

O projeto segue o padrão **MVC**, com uma camada de repositório para persistência.

### 4.1 Model (`com.folium.model`)

Contém os dados e as regras de negócio. Não depende de JavaFX.

```
Amostra (abstract) ─┬─ AmostraFolha   (área foliar, estágio de maturação)
                    └─ AmostraSolo    (profundidade, tipo de solo, umidade)

Analise (abstract) ─┬─ Processamento  (método, temperatura)
                    ├─ Extracao       (solvente, rendimento %)
                    └─ Determinacao   (composto alvo, resultado)

Usuario  ── Perfil (enum: COLETOR, ANALISTA)
```

- **Herança e polimorfismo:** `Amostra` define o fluxo comum e declara `getDetalhesEspecificos()`, implementado por folha e solo. `Analise` declara `getResumo()`, implementado por cada etapa.
- **Composição:** uma `Amostra` guarda no máximo um `Processamento`, uma `Extracao` e uma `Determinacao`.
- **Validação no próprio model:** setters e construtores lançam `IllegalArgumentException` para dados inválidos (campos vazios, código ≤ 0, área foliar ≤ 0, rendimento fora de 0–100, temperatura abaixo de −273,15 °C etc.) e `IllegalStateException` para transições de status não permitidas.
- **Ordem das datas:** a extração não pode começar antes do fim do processamento, e a determinação não pode começar antes do fim da extração. Datas são guardadas como texto `dd/MM/yyyy`; `Analise` oferece `getInicioComoData()` e `getFimComoData()` para comparação.
- **Usuário:** o login é normalizado (`trim` + minúsculas), a senha tem no mínimo 4 caracteres e só o hash SHA-256 é guardado.

### 4.2 Fluxo de status da amostra

```
Coletada e Enviada ──receber()──► Recebida ──registrarProcessamento()──► Processada
                                                                            │
                                                              registrarExtracao()
                                                                            ▼
                         Determinação Concluída ◄──registrarDeterminacao()── Extraída

Qualquer status, exceto "Determinação Concluída" e "Descartada" ──registrarDescarte()──► Descartada
```

Cada método de transição confere o status atual antes de agir, então a ordem das etapas é garantida pelo model, e não pelas telas. Os textos de status ficam centralizados em `util/Status`.

### 4.3 Repository (`com.folium.repository`)

| Classe | Arquivo | Operações |
|---|---|---|
| `AmostraRepository` | `dados/amostras.dat` | `salvar`, `buscarPorCodigo`, `listarTodas`, `listarPorMunicipio`, `listarAnalisesPorAmostra`, `atualizar`, `remover`, `quantidade`, `exportarRelatoriosTxt` |
| `UsuarioRepository` | `dados/usuarios.dat` | `salvar`, `buscarPorLogin`, `listarTodos`, `autenticar`, `atualizar`, `remover`, `quantidade`, `criarUsuariosPadraoSeVazio` |

- Os dados ficam em uma lista em memória e **todo salvar, atualizar ou remover regrava o arquivo na hora**, via `ArmazenamentoArquivo`.
- Código de amostra e login de usuário são únicos; duplicados são recusados.
- `listarTodas()` devolve uma cópia na **ordem de criação**.
- O construtor aceita o caminho do arquivo, o que permite aos testes usar uma pasta temporária.
- Na primeira execução são criados os usuários `coletor` e `analista` (senha `1234`).

### 4.4 View (`resources/com/folium/view`)

Telas FXML que apenas descrevem a interface, sem regra de negócio. Todas usam `folium.css`.

| FXML | Controller |
|---|---|
| `Login.fxml` | `LoginController` |
| `MenuColetor.fxml` | `MenuColetorController` |
| `MenuAnalista.fxml` | `MenuAnalistaController` |
| `ListaAmostras.fxml` | `ListaAmostrasController` |
| `RegistroEntradaAmostra.fxml` | `RegistroEntradaAmostraController` (cadastro e edição) |
| `RegistroProcessamentoAmostra.fxml` | `RegistroProcessamentoAmostraController` |
| `RegistroExtracaoAmostra.fxml` | `RegistroExtracaoAmostraController` |
| `RegistroDeterminacaoAmostra.fxml` | `RegistroDeterminacaoAmostraController` |
| `VisualizaRelatorio.fxml` | `VisualizaRelatorioController` |

### 4.5 Controller (`com.folium.controller`)

Recebe as ações da tela, lê os campos, valida o formato da entrada, chama o model e o repositório e mostra o resultado. Erros de regra de negócio chegam como exceções e são exibidos em alerta.

Cada tela de registro lista no combo apenas as amostras no status correto: Recebida para processamento, Processada para extração e Extraída para determinação.

### 4.6 Util (`com.folium.util`)

| Classe | Função |
|---|---|
| `Dados` | Acesso global (singleton estático) às instâncias dos dois repositórios |
| `Sessao` | Guarda o usuário logado e informa se é coletor ou analista |
| `Telas` | Troca de tela (`abrir`, `voltarAoMenu`, `sair`) e diálogos de informação, aviso, erro, confirmação e pergunta |
| `Formularios` | Leitura e validação de campos (`exigir`, `lerInteiro`, `lerDecimal`, `lerData`), período das datas, restrição do calendário e preparo do combo de amostras |
| `Status` | Constantes com os textos de status |
| `ArmazenamentoArquivo` | Leitura e gravação genérica de listas serializadas |


## 6. Testes

Os testes ficam em `src/test/java/com/folium` e cobrem o model (`Amostra`, `AmostraFolha`, `AmostraSolo`, `Analise`, `Processamento`, `Extracao`, `Determinacao`, `Usuario`) e o `UsuarioRepository`. Os testes automatizados estão descritos em `docs/QA/Plano de Testes.md` e `docs/QA/Execução dos Testes.md`. Os testes feitos pela interface (login, status inicial, ordem das etapas, persistência, relatório etc.) estão em `docs/QA/Testes Manuais feitos no programa.md`.
