# Relatório Individual - Projeto Folium (Etapa 2)

* **Aluno:** Daniel de Alcântara Araújo
* **Grupo:** 05
* **Cargo:** Engenheiro de Testes/QA

---

## 1. Atribuição de cargo e tarefas

Na Etapa 2, continuei na função de **Engenheiro de Testes/QA**. Como o sistema passou a ter interface gráfica, persistência em arquivo e perfis de usuário, as tarefas da função cresceram: ampliar os testes automatizados para as demais classes do sistema, executar testes manuais pela interface, documentar os resultados, analisar as falhas e reportar à equipe os defeitos encontrados, com a sugestão de correção.

## 2. Contribuição de acordo com a atribuição

Nesta etapa, os testes automatizados passaram a cobrir **9 classes, com 64 testes** com **JUnit 5**: `AmostraTeste`, `AmostraFolhaTeste`, `AmostraSoloTeste`, `AnaliseTeste`, `ProcessamentoTeste`, `ExtracaoTeste`, `DeterminacaoTeste`, `UsuarioTeste` e `UsuarioRepositoryTeste`. Os testes de processamento, extração e determinação, que antes estavam reunidos no `AnaliseTeste`, foram separados em uma classe de teste para cada classe do sistema, o que facilita localizar uma falha. Também foram incluídos os testes do usuário e do repositório de usuários, que cobrem o login, a senha e a persistência.

Na primeira execução, **22 testes falharam** (3 em `AmostraTeste`, 4 em `AmostraFolhaTeste`, 3 em `AmostraSoloTeste`, 5 em `AnaliseTeste`, 2 em `ProcessamentoTeste`, 3 em `ExtracaoTeste` e 2 em `DeterminacaoTeste`). A causa era a mesma em todos os casos: os construtores apenas guardavam os valores, sem validar. Após as correções no código de produção, os testes foram executados novamente, sem alterar os testes, e os 64 passaram.

### Principais contribuições:
* **Plano de Testes:** documento com os testes de cada classe, cada um com identificador (`am01`, `af01`, `as01`, `an01`, `pr01`, `ex01`, `de01` e assim por diante), o que verifica e o resultado esperado.
* **Execução dos Testes:** documento com o resultado de cada classe, organizado em tabela com total, aprovados e reprovados. Para cada classe que teve falha, registrei a execução inicial, a **atualização** após a correção, com o print do resultado, e uma tabela de **correções** com a causa e a alteração feita em cada teste que falhou.
* **Testes Manuais:** execução de 10 testes pela interface, com evidência em imagem: login com dados incorretos e com campos vazios, status inicial da amostra, telas diferentes para coletor e analista, exclusão, ordem das etapas, persistência após reiniciar o sistema e consistência do relatório. Nove tiveram êxito e um falhou (`tm-04`, datas fora de ordem entre as etapas).
* **Registro e análise dos defeitos do CRUD:** ao usar o sistema, identifiquei, junto com a equipe, problemas que os testes unitários não pegam, por serem da interface: o status que só atualizava ao sair e voltar para a tela de amostras, o aviso incorreto ao receber uma amostra, as datas de extração e determinação anteriores à etapa anterior e a lista ordenada por código, e não pela ordem de criação. Para cada um, levantei a causa e a classe responsável (`ListaAmostrasController`, `Amostra`, `Analise` e `Formularios`) e a correção proposta.

 **Dificuldades enfrentadas:** O principal desafio foi manter o plano e a execução dos testes consistentes com o código: alguns identificadores estavam diferentes entre os documentos (`am1` e `am01`) e os resultados registrados ficaram desatualizados depois das correções. Foi preciso reexecutar os testes e reorganizar o registro. Outra dificuldade foi que os testes automatizados não alcançam a interface, o que exigiu o teste manual para achar os defeitos do CRUD. Também precisei entender melhor o comportamento da tabela do JavaFX para identificar a causa do status que não atualizava.

## 3. Contribuição além do atribuído

Além das funções do meu cargo, ajudei a revisar a documentação do projeto (README e arquitetura) para que ela descrevesse o que o sistema realmente faz, acompanhei as alterações do backend e participei da análise das correções nas classes `Amostra`, `AmostraFolha`, `AmostraSolo` e nas classes de análise.

## 4. Considerações gerais

Aprendi que testes bem escritos funcionam como especificação: ao rodá-los, as validações que faltavam apareceram, como código de amostra inválido, analista vazio, umidade fora de 0 a 100%, temperatura abaixo do zero absoluto e extração sem processamento prévio. Também aprendi que os testes unitários e os testes manuais se complementam: os automatizados garantem as regras do modelo, e os manuais mostram os problemas da interface.

A etapa reforçou o papel da engenharia de qualidade: encontrar os defeitos antes de chegarem ao usuário, registrar a causa e verificar que a correção funcionou, dando segurança e confiança ao desenvolvimento do projeto.
