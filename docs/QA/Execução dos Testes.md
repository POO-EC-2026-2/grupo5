# Relatório de Execução dos Testes — FOLIUM

**Projeto:** FOLIUM  
**Grupo:** 5  
**Responsável pelos testes:** Daniel de Alcântara Araújo  

## Introdução

Neste documento serão apresentados os resultados dos testes executados em cada classe do projeto FOLIUM. Os resultados estão organizados por classe, permitindo visualizar a quantidade de testes realizados, quantos foram aprovados e quantos apresentaram falhas.

Quando ocorrerem falhas, serão identificados os respectivos testes por meio de seus IDs e descritos os problemas encontrados, permitindo acompanhar as correções necessárias.

---

## 1. AmostraTeste

<img width="550" height="275" alt="image" src="https://github.com/user-attachments/assets/f39623f9-5ed2-4928-a52b-0f6212a86399" />

| Informação | Resultado |
|---|---|
| Testes realizados | 9 |
| Testes aprovados | 6 |
| Testes reprovados | 3 |
| IDs dos testes com falha | am01, am06 e am08 |

## Atualização
<img width="536" height="272" alt="image" src="https://github.com/user-attachments/assets/b4980d00-1016-4b83-865f-1247306f8a58" />

| Informação | Resultado |
|---|---|
| Testes realizados | 9 |
| Testes aprovados | 9 |
| Testes reprovados | 0 |
| IDs dos testes com falha | Todos foram corrigidos |

## Correções:
## am-01
| Causa | Correção |
|---|---|
| receber() não validava o argumento: gravava "" como analista e mudava o status para "Recebida". O assertThrows não recebia exceção. | receber() chama validarTexto(analista, "Analista responsável") antes de agir, então texto vazio lança exceção. Também passou a exigir status "Coletada e Enviada". |

## am-06
| Causa | Correção |
|---|---|
| registrarExtracao() não conferia o status anterior. Aceitava a extração de uma amostra só "Recebida" e mudava para "Extraída". | Antes de gravar, confere status == "Processada" e processamento != null. Caso contrário lança IllegalStateException ("Extração exige processamento prévio"). Também rejeita extração nula. |

## am-08
| Causa | Correção |
|---|---|
| setCodigoAmostra() só imprimia "Erro: Código inválido" no console e seguia. O construtor terminava sem exceção, com código 0. | Agora se o codigo <= 0, lança IllegalArgumentException ("Código inválido: deve ser maior que 0"). |


## 2. AmostraFolhaTeste

<img width="539" height="228" alt="image" src="https://github.com/user-attachments/assets/eb04757e-7217-432a-897e-edb99df75982" />

| Informação | Resultado |
|---|---|
| Testes realizados | 8 |
| Testes aprovados | 4 |
| Testes reprovados | 4 |
| IDs dos testes com falha | af04, af05, af07 e af08 |

## Atualização
<img width="542" height="246" alt="image" src="https://github.com/user-attachments/assets/8b31a144-1a70-4b8f-8885-a4a6066b2b11" />

| Informação | Resultado |
|---|---|
| Testes realizados | 8 |
| Testes aprovados | 8 |
| Testes reprovados | 0 |
| IDs dos testes com falha | Todos foram corrigidos |

## Correções:
## af-04
| Causa | Correção |
|---|---|
| O construtor atribuía this.estagioMaturacao = estagioMaturacao direto, sem validar. O null era aceito. | Novo setEstagioMaturacao(), chamado pelo construtor, lança IllegalArgumentException ("Estágio de maturação é obrigatório") se for null. |

## af-05
| Causa | Correção |
|---|---|
| O construtor atribuía a área direto, sem checar o valor. O 0.0 era aceito. | Novo setAreaFoliarCm2(), chamado pelo construtor, lança IllegalArgumentException ("Área foliar deve ser maior que 0") se área <= 0. |

## af-07
| Causa | Correção |
|---|---|
| Semelhante a causa do af-05, não tinha validação, o -40 era aceito. | Correção semelhante ao af-05 |

## af-08
| Causa | Correção |
|---|---|
| Mesma causa do af-04, a string "" era aceita. | Mesma correção do af-04 |


## 3. AmostraSoloTeste

<img width="537" height="248" alt="image" src="https://github.com/user-attachments/assets/d7a155cb-6eca-4694-a29c-538aecf46fd4" />


| Informação | Resultado |
|---|---|
| Testes realizados | 8 |
| Testes aprovados | 5 |
| Testes reprovados | 3 |
| IDs dos testes com falha | as04, as06 e as07 |

## Atualização
<img width="529" height="245" alt="image" src="https://github.com/user-attachments/assets/48870594-e264-4cbe-ab2f-7ae919b936c9" />

| Informação | Resultado |
|---|---|
| Testes realizados | 8 |
| Testes aprovados | 8 |
| Testes reprovados | 0 |
| IDs dos testes com falha | Todos foram corrigidos |

## Correções:
## as-04
| Causa | Correção |
|---|---|
| O construtor atribuía this.profundidadeCm = profundidadeCm direto, sem validar. O -10.0 era aceito. | Novo setProfundidadeCm(), chamado pelo construtor, lança IllegalArgumentException ("Profundidade não pode ser negativa") se < 0. |

## as-06
| Causa | Correção |
|---|---|
| Mesma causa do as-04, a umidade era atribuída sem checagem, e o -10.0 era aceito. | Novo setUmidadePercentual(), chamado pelo construtor, lança IllegalArgumentException ("Umidade deve estar entre 0% e 100%") se < 0. |

## as-07
| Causa | Correção |
|---|---|
| Mesma causa do as-04, o 150.0 era aceito. | Correção semelhante ao as-06 |


## 4. AnaliseTeste

<img width="563" height="219" alt="image" src="https://github.com/user-attachments/assets/e24ca01e-5fb9-4467-8d95-11c22d79537c" />

| Informação | Resultado |
|---|---|
| Testes realizados | 7 |
| Testes aprovados | 2 |
| Testes reprovados | 5 |
| IDs dos testes com falha | an03, an04, an05, an06 e an07 |

## Atualização
<img width="526" height="216" alt="image" src="https://github.com/user-attachments/assets/a77d0d1f-fda6-4e5c-9cc6-00fe7f2f01bd" />

| Informação | Resultado |
|---|---|
| Testes realizados | 7 |
| Testes aprovados | 7 |
| Testes reprovados | 0 |
| IDs dos testes com falha | Todos foram corrigidos |

## Correções:
## an-03
| Causa | Correção |
|---|---|
| O construtor atribuía os campos direto, sem validar. O "" era aceito. | validarTexto(analista, "Analista") lança IllegalArgumentException se for nulo ou vazio. |

## an-04
| Causa | Correção |
|---|---|
| Mesma causa do an-03 o null era aceito. | Mesma correção do an-03 |

## an-05
| Causa | Correção |
|---|---|
| A amostra não era conferida. O null era aceito. | Lança IllegalArgumentException ("Amostra é obrigatória") se amostra == null. |

## an-06
| Causa | Correção |
|---|---|
| A data era atribuída sem checagem. O "" era aceito. | validarTexto(dataInicio, "Data de início"). |

## an-07
| Causa | Correção |
|---|---|
| Mesma causa do an-06. | validarTexto(dataFim, "Data de fim") |


## 5. DeterminacaoTeste

<img width="516" height="113" alt="image" src="https://github.com/user-attachments/assets/82df40b0-5e4d-4070-982f-1bf8ba76e3d2" />

| Informação | Resultado |
|---|---|
| Testes realizados | 4 |
| Testes aprovados | 2 |
| Testes reprovados | 2 |
| IDs dos testes com falha | de03 e de04 |

## Atualização
<img width="538" height="136" alt="image" src="https://github.com/user-attachments/assets/da320b1e-dd14-4964-9b19-44763be80102" />

| Informação | Resultado |
|---|---|
| Testes realizados | 4 |
| Testes aprovados | 4 |
| Testes reprovados | 0 |
| IDs dos testes com falha | Todos foram corrigidos |

## Correções:
## de-03
| Causa | Correção |
|---|---|
| O construtor atribuía o composto direto, sem validar. O "" era aceito. | validarTexto(compostoAlvo, "Composto alvo") lança IllegalArgumentException se for nulo ou vazio. |

## de-04
| Causa | Correção |
|---|---|
| O resultado era atribuído sem checagem. O "" era aceito. | validarTexto(resultado, "Resultado") lança IllegalArgumentException se for nulo ou vazio. |


## 6. ExtracaoTeste

<img width="531" height="134" alt="image" src="https://github.com/user-attachments/assets/50a0e05c-7c27-47a3-ab1d-9d2f3771e745" />

| Informação | Resultado |
|---|---|
| Testes realizados | 5 |
| Testes aprovados | 2 |
| Testes reprovados | 3 |
| IDs dos testes com falha | ex03, ex04 e ex05 |

## Atualização
<img width="537" height="162" alt="image" src="https://github.com/user-attachments/assets/0f8fd09d-b557-4355-9783-12851e45ed3c" />

| Informação | Resultado |
|---|---|
| Testes realizados | 5 |
| Testes aprovados | 5 |
| Testes reprovados | 0 |
| IDs dos testes com falha | Todos foram corrigidos |

## Correções:
## ex-03
| Causa | Correção |
|---|---|
| O construtor atribuía o solvente direto, sem validar. O "" era aceito. | validarTexto(solvente, "Solvente") lança IllegalArgumentException se for nulo ou vazio. |

## ex-04
| Causa | Correção |
|---|---|
| O rendimento era atribuído sem checagem. O -5.0 era aceito. | Lança IllegalArgumentException ("Rendimento deve estar entre 0% e 100%") se rendimento < 0 ou NaN. |

## ex-05
| Causa | Correção |
|---|---|
| Mesma causa do ex-04: o 150.0 era aceito. | Mesma correção do ex-04 |

## 7. ProcessamentoTeste

<img width="543" height="134" alt="image" src="https://github.com/user-attachments/assets/044c9266-efe9-494d-9be7-e9b5442dffda" />

| Informação | Resultado |
|---|---|
| Testes realizados | 5 |
| Testes aprovados | 3 |
| Testes reprovados | 2 |
| IDs dos testes com falha | pr04 e pr05 |

## Atualização
<img width="548" height="165" alt="image" src="https://github.com/user-attachments/assets/e7ba54f6-51b7-4279-8418-8b3dca0c80d7" />

| Informação | Resultado |
|---|---|
| Testes realizados | 5 |
| Testes aprovados | 5 |
| Testes reprovados | 0 |
| IDs dos testes com falha | Todos foram corrigidos |

## Correções:
## pr-04
| Causa | Correção |
|---|---|
| O construtor atribuía this.metodo = metodo direto, sem validar. O "" era aceito. | validarTexto(metodo, "Método de processamento") no construtor lança IllegalArgumentException se for nulo ou vazio. |

## pr-05
| Causa | Correção |
|---|---|
| A temperatura era atribuída sem checagem. O -300.0 era aceito. | Lança IllegalArgumentException ("Temperatura não pode ser menor que -273,15 °C") se temperatura < -273.15 ou NaN. |


## 8. UsuarioRepositoryTeste

<img width="454" height="272" alt="image" src="https://github.com/user-attachments/assets/b70e6edc-5a7d-44b7-8023-531ed3729743" />

| Informação | Resultado |
|---|---|
| Testes realizados | 9 |
| Testes aprovados | 9 |
| Testes reprovados | 0 |
| IDs dos testes com falha | Nenhum |

## 9. UsuarioTeste

<img width="491" height="269" alt="image" src="https://github.com/user-attachments/assets/c97022fc-9ed5-4348-a72e-07de94428283" />

| Informação | Resultado |
|---|---|
| Testes realizados | 9 |
| Testes aprovados | 9 |
| Testes reprovados | 0 |
| IDs dos testes com falha | Nenhum |

---

## Considerações finais

Os resultados apresentados permitem acompanhar a execução dos testes das classes do projeto FOLIUM e identificar quais pontos necessitam de correção.

Todos os testes que haviam detectado falhas nos testes, foram atualizados e apresentadas as mudanças que permitiram a correção e posteriormente, o êxito nos testes.

