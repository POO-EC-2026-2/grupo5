# Relatório Individual (Parte 2)

## 1. Atribuição de cargo e tarefas

Continuei como líder técnico do grupo, responsável pela gerência, pela organização do projeto e pela divisão das atividades entre os devs. Nesta segunda etapa, além da liderança, fiquei com o front-end do sistema (as telas em JavaFX) e com a parte de UML do projeto, e também mexi um pouco no back-end.

## 2. Contribuição de acordo com a atribuição

**Liderança.** Mantive algumas reuniões para codarmos juntos, que fizemos em chamada no Discord.  

Prints das reuniões

Pode acessar as imagens [AQUI](./prints%20reuniões/).

**Front-end.** Foi onde mais trabalhei nesta etapa. Montei as telas do sistema em JavaFX, cada uma com seu arquivo `.fxml` e seu controller:

- `Login`, com o redirecionamento para o menu de cada perfil;
- `MenuColetor` e `MenuAnalista`;
- `RegistroEntradaAmostra`, que serve para cadastrar e para editar uma amostra (folha ou solo);
- `ListaAmostras`, com busca e as ações de editar, excluir, receber e descartar;
- `RegistroProcessamentoAmostra`, `RegistroExtracaoAmostra` e `RegistroDeterminacaoAmostra`;
- `VisualizaRelatorio`, que mostra o relatório da amostra e permite salvar em `.txt`.

Fiz também o estilo visual do sistema no folium.css, ajustei o tamanho da janela e o layout das telas (as telas de etapa passaram a usar dois cartões, como a de cadastro) e liguei as telas à AmostraRepository e à sessão do usuário logado. Tirei os prints de cada tela para a pasta `docs/demonstracao-telas`.

**UML.** Fiz o diagrama de casos de uso do projeto, com os atores Coletor e Analista e as ações de cada um, que está em `docs/UML/casos-de-uso.md`.

**Commits mais relevantes nesta etapa:**

- `7b401f9fdb79d2ff3946ea1c058b984bb8abb6cf`
- `05365c50013e3dcc483a08fda6d82b077198e346`
- `9c91ac34739a48a616070804ec812276e0ab6b9d`

**Principais dificuldades:** o ambiente, principalmente. O App não abria pelo botão Run do VS Code e dava um erro de main que pedia para retornar {0},, e a solução foi rodar pelo maven e usar uma classe Launcher, que apartir daí consegui rodar ela diretamente pelo jdk sem usar o comando do Maven. Também precisei instalar e configurar o Maven. Uma grande dificuldade foi que, para rodar precisava de reorganizar as pastas, nisso, precisei colocar package em todas as classes que foram mudadas seguindo a estrutura planejada.

Print do erro ao Run no VSCode

Pode acessar a imagem [AQUI](./image.png/)

## 3. Contribuição além do atribuído

Além do front e do UML, mexi um pouco no back-end. Na parte 1 eu tinha feito a AmostraRepository.java, e agora fiz a classe Login que cria 2 usuários Coletor e Analista, e a senha de cada um, isso na primeira vez que entramos no app.
Trabalhei também na organização das pastas no github.

## 4. Considerações gerais

Nesta etapa aprendi a montar uma interface com JavaFX e FXML, a separar bem a tela (FXML), o controle (controller) e os dados (model e repository), e a usar o UML para representar o sistema antes e depois de programar. 
Concluindo, o sistema ficou funcional, o fluxo completo da amostra (coleta, recebimento, processamento, extração, determinação e relatório) funcionando pela interface.
