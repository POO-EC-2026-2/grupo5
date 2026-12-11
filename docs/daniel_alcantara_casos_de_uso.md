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
