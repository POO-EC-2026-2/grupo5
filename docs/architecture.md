# Arquitetura do Projeto


## 1. Visão Geral



## 2. Stack Principal



## 3. Estrutura de Pastas
```
grupo5/
└── src/
    └── main/
        ├── java/
        │   └── com/folium/
        │       ├── App.java             # Classe principal que inicia a aplicação
        │       ├── controller/          # Controladores das telas FXML
        │       ├── model/               # Classes de domínio (ex: Usuario, Produto)
        │       ├── dao/                 # Acesso ao banco de dados (ou repository)
        │       ├── service/             # Regras de negócio
        │       └── util/                # 
        │
        └── resources/
            └── com/folium/
                ├── view/                # Arquivos visuais .fxml
                ├── css/                 # Folhas de estilo .css
                └── images/              # Ícones e imagens do sistema


```


## 4. Fluxo de Requisição





## 5. Decisões Arquiteturais
Arquitetura MVC

**Model** (Modelo): Gerencia os dados, estado da aplicação, acesso ao banco de dados e as regras de negócio.

**View** (Visão): Exibe as informações ao usuário e capta interações na tela (como telas, formulários e componentes visuais), sem conter regras de negócio.

**Controller** (Controlador): Recebe as ações do usuário, valida entradas, coordena a comunicação entre Model e View e define o que deve ser exibido em resposta.

**Banco de Dados**: OrmLite
