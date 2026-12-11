# Relatório de Execução dos Testes Manuais — FOLIUM
**Projeto:** FOLIUM  
**Grupo:** 5  
**Responsável pelos testes:** Daniel de Alcântara Araújo  


## Introdução

Neste documento serão registrados os resultados dos testes manuais realizados diretamente na aplicação FOLIUM. Diferentemente dos testes automatizados, que verificam métodos e comportamentos específicos por meio do JUnit, estes testes têm como objetivo avaliar o funcionamento das funcionalidades do sistema pela interface gráfica.

As verificações abrangem as operações de cadastro, consulta, atualização e exclusão de registros (CRUD), além da validação dos dados informados e do comportamento da aplicação durante a utilização.

Para cada teste serão apresentados seu identificador, a funcionalidade avaliada, o procedimento realizado, o resultado esperado e o resultado obtido. Quando forem identificadas falhas, elas serão documentadas para permitir seu acompanhamento e posterior correção.

---

### tm-01 — Impedimento de login com dados incorretos

| Informação | Descrição |
|---|---|
| Funcionalidade | Autenticação de usuário |
| Procedimento | Acessar a tela de login, inserir credenciais incorretas, como usuário ou senha inválidos, e tentar realizar o login. |
| Resultado esperado | O sistema deve impedir o acesso e apresentar uma mensagem informando que as credenciais são inválidas. |
| Resultado obtido | A preencher após a execução. |

### tm-02 — Autenticação com variações entre letras maiúsculas e minúsculas na senha

| Informação | Descrição |
|---|---|
| Funcionalidade | Validação de senha |
| Procedimento | Realizar o login utilizando a senha cadastrada e, em seguida, repetir a operação alterando as letras entre maiúsculas e minúsculas. |
| Resultado esperado | Verificar se o sistema aceita a senha independentemente da utilização de letras maiúsculas ou minúsculas, conforme o comportamento definido para a autenticação. |
| Resultado obtido | A preencher após a execução. |


### tm-03 — Verificação do status inicial da amostra após o cadastro

| Informação | Descrição |
|---|---|
| Funcionalidade | Cadastro de amostras |
| Procedimento | Realizar o cadastro de uma nova amostra e, após concluir a operação, verificar o status apresentado pelo sistema. |
| Resultado esperado | A amostra cadastrada deve aparecer com os status **Coletada** e **Enviada**, conforme o fluxo definido para o sistema. |
| Resultado obtido | A preencher após a execução. |


### tm-04 — Validação de datas anteriores à coleta

| Informação | Descrição |
|---|---|
| Funcionalidade | Registro de processamento, extração e determinação |
| Procedimento | Realizar o cadastro de uma amostra e informar, nas etapas de processamento, extração e determinação, datas anteriores à data registrada para a coleta. |
| Resultado esperado | O sistema deve impedir o registro de datas anteriores à coleta |
| Resultado obtido | A preencher após a execução. |

### tm-05 — Tentativa de login com campos vazios

| Informação | Descrição |
|---|---|
| Funcionalidade | Autenticação de usuário |
| Procedimento | Acessar a tela de login e tentar entrar sem preencher o usuário, a senha ou ambos. |
| Resultado esperado | O sistema deve impedir o login e informar que os campos obrigatórios precisam ser preenchidos. |
| Resultado obtido | A preencher após a execução. |

### tm-06 — Redirecionamento conforme o perfil do usuário

| Informação | Descrição |
|---|---|
| Funcionalidade | Controle de acesso |
| Procedimento | Realizar o login com um usuário do perfil COLETOR e, posteriormente, com um usuário do perfil ANALISTA. |
| Resultado esperado | Cada usuário deve ser direcionado à interface correspondente ao seu perfil. |
| Resultado obtido | A preencher após a execução. |

### tm-07 — Exclusão de uma amostra cadastrada

| Informação | Descrição |
|---|---|
| Funcionalidade | Exclusão de amostras |
| Procedimento | Selecionar uma amostra existente, solicitar sua exclusão e confirmar a operação. |
| Resultado esperado | O sistema deve excluir o registro e removê-lo da listagem de amostras. |
| Resultado obtido | A preencher após a execução. |

### tm-08 — Impedimento de execução de etapas fora da sequência

| Informação | Descrição |
|---|---|
| Funcionalidade | Controle do ciclo de vida da amostra |
| Procedimento | Tentar registrar uma extração sem processamento anterior e uma determinação sem extração anterior. |
| Resultado esperado | O sistema deve impedir operações realizadas fora da sequência estabelecida para o ciclo de análise. |
| Resultado obtido | A preencher após a execução. |

### tm-09 — Verificação da persistência dos dados após reiniciar o sistema

| Informação | Descrição |
|---|---|
| Funcionalidade | Persistência de dados |
| Procedimento | Cadastrar uma amostra, fechar completamente o sistema, abri-lo novamente e consultar o registro realizado. |
| Resultado esperado | A amostra deve continuar cadastrada e apresentar as mesmas informações registradas anteriormente. |
| Resultado obtido | A preencher após a execução. |

### tm-10 — Verificação da consistência das informações do relatório

| Informação | Descrição |
|---|---|
| Funcionalidade | Geração de relatórios |
| Procedimento | Consultar o relatório de uma amostra que tenha passado pelas etapas de processamento, extração e determinação. |
| Resultado esperado | O relatório deve apresentar corretamente os dados cadastrais da amostra, as etapas realizadas, os responsáveis, as datas e os resultados registrados. |
| Resultado obtido | A preencher após a execução. |
