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
| Resultado obtido | Êxito. Sistema apresentou mensagem informando dados incorretos |
## Evidência:
<img width="700" alt="tm-01" src="https://github.com/user-attachments/assets/2c4e0e10-0437-4152-ae54-99933ce37997" />


### tm-02 — Autenticação com variações entre letras maiúsculas e minúsculas na senha

| Informação | Descrição |
|---|---|
| Funcionalidade | Validação de senha |
| Procedimento | Realizar o login utilizando a senha cadastrada e, em seguida, repetir a operação alterando as letras entre maiúsculas e minúsculas. |
| Resultado esperado | Verificar se o sistema aceita a senha independentemente da utilização de letras maiúsculas ou minúsculas, conforme o comportamento definido para a autenticação. |
| Resultado obtido | Êxito. Sistema apresentou mensagem informando dados incorretos |
## Evidência:
<img width="700" alt="tm-02" src="https://github.com/user-attachments/assets/cbd45b4a-0e26-4c70-b262-7d0f89f93a59" />



### tm-03 — Verificação do status inicial da amostra após o cadastro

| Informação | Descrição |
|---|---|
| Funcionalidade | Cadastro de amostras |
| Procedimento | Realizar o cadastro de uma nova amostra e, após concluir a operação, verificar o status apresentado pelo sistema. |
| Resultado esperado | A amostra cadastrada deve aparecer com os status **Coletada** e **Enviada**, conforme o fluxo definido para o sistema. |
| Resultado obtido | Êxito. A amostra aparece como coletada e enviada após o cadastro |
## Evidência:
<img width="700" alt="tm-03 1" src="https://github.com/user-attachments/assets/3337d736-7f0e-4227-9c7c-734c34d2fe71" />
<img width="700" alt="tm-03 2" src="https://github.com/user-attachments/assets/53399a05-8ce1-4e6c-a7d9-0bfee79ab7b5" />


### tm-04 — Validação de datas anteriores à coleta

| Informação | Descrição |
|---|---|
| Funcionalidade | Registro de processamento, extração e determinação |
| Procedimento | Realizar o cadastro de uma amostra e informar, nas etapas de processamento, extração e determinação, datas anteriores à data registrada para a coleta. |
| Resultado esperado | O sistema deve impedir o registro de datas anteriores à coleta |
| Resultado obtido | Falha. O sistema permite cadastrar datas anteriores entre as datas |
## Evidência:
<img width="700" alt="tm-04" src="https://github.com/user-attachments/assets/fb9ac104-a808-42de-b332-4b80fadcedd9" />


### tm-05 — Tentativa de login com campos vazios

| Informação | Descrição |
|---|---|
| Funcionalidade | Autenticação de usuário |
| Procedimento | Acessar a tela de login e tentar entrar sem preencher o usuário, a senha ou ambos. |
| Resultado esperado | O sistema deve impedir o login e informar que os campos obrigatórios precisam ser preenchidos. |
| Resultado obtido | Êxito. Sistema acusa dados incorretos |
## Evidência:
<img width="700" alt="tm-05" src="https://github.com/user-attachments/assets/cca4184a-6c63-4c25-97f0-7ecdb4e24650" />


### tm-06 — Redirecionamento conforme o perfil do usuário

| Informação | Descrição |
|---|---|
| Funcionalidade | Controle de acesso |
| Procedimento | Realizar o login com um usuário do perfil COLETOR e, posteriormente, com um usuário do perfil ANALISTA. |
| Resultado esperado | Cada usuário deve ser direcionado à interface correspondente ao seu perfil. |
| Resultado obtido | Êxito. Sistema apresenta as telas diferentes para o perfil coletor e perfil analista |
## Evidência:
<img width="700" alt="tm-06 1" src="https://github.com/user-attachments/assets/fe0f83d5-6a0e-4880-8be0-977442622226" />
<img width="700" alt="tm-06 2" src="https://github.com/user-attachments/assets/47a0d731-f5b4-4acf-adf7-cf95f647085a" />


### tm-07 — Exclusão de uma amostra cadastrada

| Informação | Descrição |
|---|---|
| Funcionalidade | Exclusão de amostras |
| Procedimento | Selecionar uma amostra existente, solicitar sua exclusão e confirmar a operação. |
| Resultado esperado | O sistema deve excluir o registro da amostra |
| Resultado obtido | Êxito. A amostra foi descartada |
## Evidência:
<img width="700" alt="tm-07" src="https://github.com/user-attachments/assets/7d377835-b9c2-4431-9297-3f5066b76170" />


### tm-08 — Impedimento de execução de etapas fora da sequência

| Informação | Descrição |
|---|---|
| Funcionalidade | Controle do ciclo de vida da amostra |
| Procedimento | Tentar registrar uma extração sem processamento anterior e uma determinação sem extração anterior. |
| Resultado esperado | O sistema deve impedir operações realizadas fora da sequência estabelecida para o ciclo de análise. |
| Resultado obtido | Êxito. Para prosseguir com as etapas seguintes, a amostra deve seguir a ordem imposta, ao tentar pular alguma etapa, a amostra não aparece na opção de selecionar |
## Evidência:
<img width="700" alt="tm-08 1" src="https://github.com/user-attachments/assets/c3e7e7e3-08a3-4322-bbeb-3fe0533c0146" />
<img width="700" alt="tm-08 2" src="https://github.com/user-attachments/assets/fe70c327-ad38-4897-803e-231650c4564d" />


### tm-09 — Verificação da persistência dos dados após reiniciar o sistema

| Informação | Descrição |
|---|---|
| Funcionalidade | Persistência de dados |
| Procedimento | Cadastrar uma amostra, fechar completamente o sistema, abri-lo novamente e consultar o registro realizado. |
| Resultado esperado | A amostra deve continuar cadastrada e apresentar as mesmas informações registradas anteriormente. |
| Resultado obtido | Êxito. Mesmo após fechar, as amostras ainda se mantém no programa |
## Evidência:
<img width="700" alt="tm-09" src="https://github.com/user-attachments/assets/02f42d15-6df4-4f01-89c5-a0740597e669" />


### tm-10 — Verificação da consistência das informações do relatório

| Informação | Descrição |
|---|---|
| Funcionalidade | Geração de relatórios |
| Procedimento | Consultar o relatório de uma amostra que tenha passado pelas etapas de processamento, extração e determinação. |
| Resultado esperado | O relatório deve apresentar corretamente os dados cadastrais da amostra, as etapas realizadas, os responsáveis, as datas e os resultados registrados. |
| Resultado obtido | Êxito. A amostra é aceita em todas as etapas e ao final, indo na opção "Relatórios", é mostrado todos os dados de uma amostra selecionada |
## Evidência:
<img width="700" alt="tm-10" src="https://github.com/user-attachments/assets/8981881f-d51a-4a8d-aef0-abe5b0989923" />

