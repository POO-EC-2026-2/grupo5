# Relatório Individual - Projeto Folium (Etapa 1)

* **Aluno:** Daniel de Alcântara Araújo
* **Grupo:** 05
* * **Cargo:** Engenheiro de Testes/QA

---

## 1. Atribuição de cargo e tarefas

Na equipe, fiquei responsável pela função de **Engenheiro de Testes/QA**. As tarefas atribuídas a essa função foram de elaborar e implementar os testes automatizados das classes do sistema, montar o plano de testes, analisar os resultados e propor as correções necessárias nas classes de produção.

## 2. Contribuição de acordo com a atribuição

Foram realizados os testes nas classes `AmostraTeste`, `AmostraFolhaTeste`, `AmostraSoloTeste` e `AnaliseTeste`, com **JUnit 5**. Após determinar os resultados, informei a equipe sobre as inconsistências encontradas e logo foi feita a correção das mesmas.

### Principais contribuições:
* **Commit `99d075b`:** Criei as 3 classes de teste, sendo elas: `AmostraTeste`, `AmostraFolhaTeste` e `AmostraSoloTeste`. Utilizei inicialmente a branch `testes-classes` e, logo após anexá-las e verificar cada uma, realizei o *pull request* para adicioná-las à branch `main`.
* **Commit `3c402f9`:** Foi criada a classe de teste `AnaliseTeste`; nela foram feitos 21 testes utilizando o JUnit, para validar se os dados básicos (datas, analista e amostra) são salvos corretamente e bloqueiam a criação caso algum campo obrigatório esteja vazio ou nulo.
* **Commit `72a14e3`:** Foi criada uma nova branch chamada `Correções`; nela, a partir da análise dos resultados que obtive dos testes das classes `AmostraTeste`, `AmostraFolhaTeste` e `AmostraSoloTeste`, foram realizadas as devidas correções do código e, logo após checar se estavam todas corretas, foi feito um *pull request* para mandar as classes corrigidas na branch `main`.

 **Dificuldades enfrentadas:** Tive dificuldades inicialmente devido a não ter familiaridade em usar o JUnit; tive que aprender sobre a ferramenta para poder utilizá-la, e também demandou um certo tempo até achar e implementar a correção de cada problema encontrado.

## 3. Contribuição além do atribuído

Além das funções do meu cargo, também realizei a organização de pastas do projeto, acompanhei a criação das classes do backend e implementei as correções dos problemas encontrados nas classes Amostra, AmostraFolha e AmostraSolo.

## 4. Considerações gerais

Aprendi a elaborar testes de unidade com JUnit 5 e a escrever comentários que descrevem com precisão o que cada teste verifica. Vi que os testes funcionam como especificação: ao rodá-los, as validações que faltavam nas classes apareceram, como código de amostra inválido, analista vazio, umidade fora de 0 a 100% e extração sem processamento prévio.

A implementação dos testes automatizados cumpriu o papel fundamental da engenharia de qualidade (QA) ao blindar o código contra falhas humanas e inconsistências físicas, permitindo segurança e confiança no desenvolvimento do projeto.

