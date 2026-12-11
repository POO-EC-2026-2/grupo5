## Diagrama de Casos de Uso - FOLIUM

```plantuml
@startuml
skinparam actorStyle awesome
left to right direction

actor Coletor

rectangle "FOLIUM" {
  usecase "Fazer login" as UC0
  usecase "Cadastrar amostra" as UC1
  usecase "Editar amostra" as UC2
  usecase "Excluir amostra" as UC3
  usecase "Consultar minhas amostras" as UC4
  usecase "Consultar amostras" as UC5
  usecase "Receber amostra" as UC6
  usecase "Registrar processamento" as UC7
  usecase "Registrar extração" as UC8
  usecase "Registrar determinação" as UC9
  usecase "Descartar amostra" as UC10
  usecase "Visualizar relatório" as UC11
  usecase "Visualizar e exportar relatório" as UC12
}

actor Analista

Coletor --> UC0
Coletor --> UC1
Coletor --> UC2
Coletor --> UC3
Coletor --> UC4
Coletor --> UC11

UC0 <-- Analista
UC5 <-- Analista
UC6 <-- Analista
UC7 <-- Analista
UC8 <-- Analista
UC9 <-- Analista
UC10 <-- Analista
UC12 <-- Analista
@enduml
```

![Diagrama de Casos de uso em uml](https://plantuml.com/plantuml/png/TTBTgjD040Vm-tsAiVU19gtz095ALH0KGQdtusPC5_UZp4wmLdmQBto0ymXziPESat2IRSxLPlxvxGx9pYuAijJEgXTo94UWMRAAYRoAFuq_8QC3r1Bug_os1FYBOd2aBFqGa01iggD0QPYqcE2LUh2m3vQQLQasHrzPWjdxpny_73xDu8y2g2DfZ6s85sAmeJ9-1XZXi9yFN--nn2YC3EX2-z2XV8ZUbKPkH34IPsrhavB5g5FmiRRjESxu8yRUnWul9t6gNWxL5zBqdTAkgp6fpEFtdJXeYX4TUGaTNKzJEZVBzV_rN-ysqwua8NR6Z-nsQDzIrCXo-tj7b_3Dn1gjkJICoQ9SxzY4NkRFI08wdmBBvAP2_UqdvOr7QwAWKjtCG9QzRiSWgVEaBf9waTJBT7-kL7CglCgofvxDXQN1AWtMQR19WsqQvFERf1WdE_9bxUmz)
