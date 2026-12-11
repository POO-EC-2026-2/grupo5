# Plano de Testes - Folium

**Grupo 5**  
**Membro:** Daniel de Alcântara Araújo

Neste documento será apresentada a lista de testes definidos para o projeto Folium. Para a implementação dos testes automatizados, foi utilizada a biblioteca **JUnit Jupiter**.

Abaixo, separados por classe, estão a identificação de cada teste e o que ele verifica. O documento descreve os objetivos e as verificações realizadas pelos casos de teste, sem apresentar resultados de execução.

## Classe AmostraTeste

| Testes | O que verifica |
|---|---|
| `am01_receberComAnalistaVazioDeveSerRecusado()` | Verifica se a operação de recebimento da amostra rejeita uma identificação de analista vazia. |
| `am02_amostraNovaComecaComoColetadaEEnviada()` | Verifica se uma amostra recém-criada recebe inicialmente o status **Coletada e Enviada**. |
| `am03_receberMudaStatusParaRecebida()` | Verifica se o recebimento realizado com um analista válido altera o status da amostra para **Recebida**. |
| `am04_processamentoMudaStatusParaProcessada()` | Verifica se, após o recebimento e o registro de um processamento, o status da amostra passa para **Processada**. |
| `am05_fluxoCompletoTerminaEmDeterminacaoConcluida()` | Verifica o fluxo sequencial de recebimento, processamento, extração e determinação, observando o status ao final das etapas. |
| `am06_extracaoSemProcessamentoDeveSerRecusada()` | Verifica se o sistema impede o registro de uma extração quando a amostra ainda não passou pelo processamento. |
| `am07_descarteMudaStatusParaDescartada()` | Verifica se o registro do descarte altera o status da amostra para **Descartada**. |
| `am08_codigoNegativoOuZeroDeveSerRecusado()` | Verifica se a criação de uma amostra rejeita códigos iguais a zero ou negativos. |
| `am09_relatorioDeAmostraNovaMostraProcessamentoPendente()` | Verifica se o relatório de uma amostra sem processamento registrado informa que essa etapa está pendente. |

## Classe AmostraFolhaTeste

| Testes | O que verifica |
|---|---|
| `af01_gettersDevemRetornarAreaEMaturacaoDoConstrutor()` | Verifica se os métodos de consulta retornam corretamente a área foliar e o estágio de maturação informados na criação do objeto. |
| `af02_gettersHerdadosDaAmostraDevemFuncionarNaFolha()` | Verifica se a amostra de folha disponibiliza corretamente os atributos herdados da classe `Amostra`, como código, município e status. |
| `af03_detalhesEspecificosDevemMostrarDadosDaFolha()` | Verifica se o método de detalhes específicos apresenta a identificação do tipo folha, a área foliar e o estágio de maturação. |
| `af04_estagioDeMaturacaoNuloDeveSerRecusado()` | Verifica se a criação de uma amostra de folha rejeita um estágio de maturação nulo. |
| `af05_areaFoliarIgualAZeroDeveSerRecusada()` | Verifica se a criação de uma amostra de folha rejeita área foliar igual a zero. |
| `af06_folhaDeveSeguirOFluxoHerdadoDaAmostra()` | Verifica se a amostra de folha executa o fluxo herdado de recebimento e registro de processamento, atualizando o status correspondente. |
| `af07_areaFoliarNegativaDeveSerRecusada()` | Verifica se a criação de uma amostra de folha rejeita valores negativos para a área foliar. |
| `af08_estagioDeMaturacaoVazioDeveSerRecusado()` | Verifica se a criação de uma amostra de folha rejeita um estágio de maturação informado como texto vazio. |

## Classe AmostraSoloTeste

| Testes | O que verifica |
|---|---|
| `as01_gettersDevemRetornarOsValoresDoConstrutor()` | Verifica se os métodos de consulta retornam corretamente a profundidade, o tipo de solo e o percentual de umidade informados no construtor. |
| `as02_gettersHerdadosDaAmostraDevemFuncionarNoSolo()` | Verifica se a amostra de solo disponibiliza corretamente atributos herdados da classe `Amostra`, incluindo código, município e status. |
| `as03_detalhesEspecificosDevemMostrarDadosDoSolo()` | Verifica se os detalhes específicos da amostra apresentam o tipo solo, a profundidade, a classificação do solo e a umidade. |
| `as04_profundidadeNegativaDeveSerRecusada()` | Verifica se a criação de uma amostra de solo rejeita uma profundidade negativa. |
| `as05_soloDeveSeguirOFluxoHerdadoDaAmostra()` | Verifica se a amostra de solo permite o recebimento e o registro do descarte, atualizando seu status para **Descartada**. |
| `as06_umidadeNegativaDeveSerRecusada()` | Verifica se a criação de uma amostra de solo rejeita percentual de umidade inferior a zero. |
| `as07_umidadeAcimaDeCemDeveSerRecusada()` | Verifica se a criação de uma amostra de solo rejeita percentual de umidade superior a 100%. |
| `as08_relatorioDeveIncluirOsDetalhesDoSolo()` | Verifica se o relatório geral da amostra inclui as informações específicas referentes ao solo. |

## Classe AnaliseTeste

| Testes | O que verifica |
|---|---|
| `an01_gettersDaAnaliseDevemRetornarValoresDoConstrutor()` | Verifica se os métodos herdados da classe `Analise` retornam as datas de início, a data de fim e o nome do analista informados no construtor de um processamento. |
| `an02_getAmostraDeveRetornarAMesmaAmostraDoConstrutor()` | Verifica se os objetos de processamento, extração e determinação mantêm a mesma referência de amostra recebida em seus construtores. |
| `an03_analistaVazioDeveSerRecusado()` | Verifica se a criação de uma análise rejeita o nome do analista vazio. |
| `an04_analistaNuloDeveSerRecusado()` | Verifica se a criação de uma análise rejeita o nome do analista nulo. |
| `an05_amostraNulaDeveSerRecusada()` | Verifica se a criação de uma análise rejeita uma referência nula para a amostra associada. |
| `an06_dataInicioVaziaDeveSerRecusada()` | Verifica se a criação de uma análise rejeita uma data de início vazia. |
| `an07_dataFimVaziaDeveSerRecusada()` | Verifica se a criação de uma análise rejeita uma data de fim vazia. |

## Classe DeterminacaoTest

| Testes | O que verifica |
|---|---|
| `de01_gettersDevemRetornarCompostoEResultadoDoConstrutor()` | Verifica se os métodos de consulta retornam o composto-alvo e o resultado informados na criação da determinação. |
| `de02_resumoDeveMostrarDadosDaDeterminacao()` | Verifica se o resumo da determinação apresenta a identificação da amostra, o composto-alvo, o resultado, o analista e o período informado. |
| `de03_compostoAlvoVazioDeveSerRecusado()` | Verifica se a criação de uma determinação rejeita um composto-alvo vazio. |
| `de04_resultadoVazioDeveSerRecusado()` | Verifica se a criação de uma determinação rejeita um resultado vazio. |

## Classe ExtracaoTest

| Testes | O que verifica |
|---|---|
| `ex01_gettersDevemRetornarSolventeERendimentoDoConstrutor()` | Verifica se os métodos de consulta retornam corretamente o solvente utilizado e o rendimento percentual informado na extração. |
| `ex02_resumoDeveMostrarDadosDaExtracao()` | Verifica se o resumo da extração apresenta a amostra associada, o solvente, o rendimento, o analista e as datas de início e fim. |
| `ex03_solventeVazioDeveSerRecusado()` | Verifica se a criação de uma extração rejeita o nome do solvente vazio. |
| `ex04_rendimentoNegativoDeveSerRecusado()` | Verifica se a criação de uma extração rejeita um rendimento percentual negativo. |
| `ex05_rendimentoAcimaDeCemDeveSerRecusado()` | Verifica se a criação de uma extração rejeita um rendimento percentual superior a 100%. |

## Classe ProcessamentoTest

| Testes | O que verifica |
|---|---|
| `pr01_gettersDevemRetornarMetodoETemperaturaDoConstrutor()` | Verifica se os métodos de consulta retornam corretamente o método de processamento e a temperatura informados no construtor. |
| `pr02_resumoDeveMostrarDadosDoProcessamento()` | Verifica se o resumo do processamento apresenta a amostra associada, o método, a temperatura, o analista e as datas de início e fim. |
| `pr03_relatorioDaAmostraDeveIncluirResumoDoProcessamento()` | Verifica se o relatório da amostra inclui o resumo do processamento depois que essa análise é registrada. |
| `pr04_metodoVazioDeveSerRecusado()` | Verifica se a criação de um processamento rejeita um método informado como texto vazio. |
| `pr05_temperaturaAbaixoDoZeroAbsolutoDeveSerRecusada()` | Verifica se a criação de um processamento rejeita uma temperatura inferior ao zero absoluto de -273,15 °C. |

## Classe UsuarioRepositoryTeste

| Testes | O que verifica |
|---|---|
| `ur01_salvarEBuscarPorLogin()` | Verifica o cadastro de um usuário no repositório e sua localização por login, considerando a normalização entre letras maiúsculas e minúsculas. |
| `ur02_loginDuplicadoDeveSerRecusado()` | Verifica se o repositório impede o cadastro de dois usuários com o mesmo login, mesmo quando a diferença está apenas em letras maiúsculas ou minúsculas. |
| `ur03_autenticarComDadosCorretosDeveFuncionar()` | Verifica se a autenticação localiza o usuário e reconhece a combinação correta de login e senha. |
| `ur04_autenticarComSenhaErradaDeveFalhar()` | Verifica se a autenticação não reconhece um usuário quando a senha informada está incorreta. |
| `ur05_autenticarUsuarioInexistenteDeveFalhar()` | Verifica o comportamento da autenticação para um login inexistente e para parâmetros nulos. |
| `ur06_usuariosDevemPersistirNoArquivo()` | Verifica se os dados cadastrados permanecem disponíveis quando um novo repositório é criado utilizando o mesmo caminho de arquivo. |
| `ur07_usuariosPadraoNaoDevemDuplicar()` | Verifica se a criação dos usuários padrão pode ser chamada mais de uma vez sem cadastrar duplicatas. |
| `ur08_removerDeveTirarOUsuario()` | Verifica a remoção de um usuário pelo login e a resposta do repositório quando se tenta remover novamente o mesmo usuário. |
| `ur09_atualizarDeveGravarASenhaNova()` | Verifica se a alteração de senha é persistida no arquivo e se a autenticação posterior utiliza a nova senha, não a anterior. |

## Classe UsuarioTeste

| Testes | O que verifica |
|---|---|
| `us01_gettersDevemRetornarOsValoresDoConstrutor()` | Verifica se os métodos de consulta retornam nome, login normalizado e perfil informados na criação do usuário. |
| `us02_senhaCorretaDeveConferir()` | Verifica se o método de conferência reconhece a senha correta do usuário. |
| `us03_senhaErradaOuNulaNaoDeveConferir()` | Verifica se o método de conferência rejeita uma senha incorreta ou nula. |
| `us04_senhaCurtaDeveSerRecusada()` | Verifica se a criação do usuário rejeita uma senha que não atende ao tamanho mínimo definido pela classe. |
| `us05_nomeVazioDeveSerRecusado()` | Verifica se a criação do usuário rejeita um nome vazio. |
| `us06_loginVazioDeveSerRecusado()` | Verifica se a criação do usuário rejeita um login vazio. |
| `us07_perfilNuloDeveSerRecusado()` | Verifica se a criação do usuário rejeita um perfil nulo. |
| `us08_alterarSenhaComSenhaAtualErradaDeveSerRecusado()` | Verifica se a alteração de senha é impedida quando a senha atual informada não corresponde à senha cadastrada. |
| `us09_alterarSenhaDeveValerASenhaNova()` | Verifica se, após a alteração de senha, a nova senha é reconhecida e a senha anterior deixa de ser válida. |

## Organização da cobertura de testes

Os casos de teste estão distribuídos entre as classes de modelo e a classe de repositório, cobrindo os seguintes aspectos:

- **Amostras:** validação de código, status inicial, transições de estado, fluxo de análise, descarte e conteúdo dos relatórios.
- **Amostra de folha:** atributos específicos, dados herdados, detalhes da amostra e validação de área foliar e estágio de maturação.
- **Amostra de solo:** atributos específicos, dados herdados, detalhes da amostra, validações de profundidade e umidade e conteúdo do relatório.
- **Análises:** associação com a amostra, dados comuns, validação de analista e datas.
- **Processamento, extração e determinação:** atributos específicos, composição dos resumos e validação dos dados de cada etapa.
- **Usuários:** dados cadastrais, autenticação, alteração de senha e validações.
- **Repositório de usuários:** cadastro, busca, duplicidade de login, autenticação, persistência em arquivo, criação de usuários padrão, atualização e remoção.
