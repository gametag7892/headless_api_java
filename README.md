# API REST Segura - Consulta SQL Server com Spring Boot & JWT

API RESTful desenvolvida em Java com **Spring Boot**, **Spring Data JPA** e **Spring Security** para exposição segura de dados provenientes de uma *View* no **Microsoft SQL Server**, utilizando autenticação *Stateless* via **JWT (JSON Web Token)**.

---

## 🛠️ Tecnologias Utilizadas

* **Java 21**
* **Spring Boot** (Web, Data JPA, Security)
* **JJWT (Java JWT)** — Geração e validação de tokens de acesso
* **Microsoft SQL Server** — Driver JDBC (`mssql-jdbc`)
* **Gradle** — Gerenciamento de dependências e build

---

## 📁 Estrutura do Projeto

```text
app.local.api/
├── ApiApplication.java               # Classe principal da aplicação
├── config/
│   └── SecurityConfigurations.java   # Configurações de acesso, filtros e usuário em memória
├── controller/
│   ├── AuthController.java           # Endpoint público para autenticação (/login)
│   └── ConsultaController.java       # Endpoints protegidos para consulta na View (/dados)
├── dto/
│   ├── LoginRequest.java             # Payload de entrada para login
│   └── TokenResponse.java            # Payload de saída com o token JWT
├── model/
│   └── SuaView.java                  # Entidade imutável mapeando a View do SQL Server
├── repository/
│   └── SuaViewRepository.java        # Interface JpaRepository para consultas
└── security/
    ├── SecurityFilter.java           # Filtro interceptador de requisições HTTP
    └── TokenService.java             # Serviço de assinatura e validação do JWT
```

---

## ⚙️ Configuração do Ambiente

1. Clone o repositório:
   ```bash
   git clone https://github.com
   cd seu-repositorio
   ```

2. Configure o arquivo `src/main/resources/application.properties` com os dados do seu SQL Server e a chave secreta do JWT (use o `application.properties.example` como base):
   ```properties
   spring.datasource.url=jdbc:sqlserver://localhost:1433;databaseName=seu_banco;encrypt=true;trustServerCertificate=true;
   spring.datasource.username=seu_usuario
   spring.datasource.password=sua_senha

   spring.jpa.hibernate.ddl-auto=none

   api.security.token.secret=sua-chave-secreta-com-pelo-menos-32-caracteres
   ```

3. Execute o projeto via Gradle:
   ```bash
   ./gradlew bootRun
   ```
   A API estará disponível em `http://localhost:8080`.

---

## 🔐 Autenticação e Endpoints

Todas as rotas da API são protegidas por padrão, exceto o endpoint de login.

### 1. Gerar Token de Acesso
* **Rota:** `POST /login`
* **Autenticação:** Não requerida
* **Body (JSON):**
  ```json
  {
    "login": "admin",
    "senha": "123456"
  }
  ```
* **Resposta (`200 OK`):**
  ```json
  {
    "token": "eyJhbGciOiJIUzI1NiJ9..."
  }
  ```

---

### 2. Consultar Dados da View
Para acessar os endpoints abaixo, inclua o token obtido no cabeçalho da requisição:
`Authorization: Bearer <seu_token>`

* **Listar todos os registros:**
  * **Rota:** `GET /dados`
* **Buscar por ID:**
  * **Rota:** `GET /dados/{id}`
* **Filtrar por período:**
  * **Rota:** `GET /dados/periodo?inicio=2026-01-01&fim=2026-12-31`

---

## 🧪 Como Testar (Insomnia / Postman)

1. Envie uma requisição `POST` para `http://localhost:8080/login` com o JSON de credenciais.
2. Copie o valor do campo `token` retornado.
3. Crie uma requisição `GET` para `http://localhost:8080/dados`.
4. Na aba **Auth**, selecione **Bearer Token** e cole o token copiado.
5. Envie a requisição para visualizar os registros retornados pela *View*.
