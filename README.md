# Filmes API — Spring Boot

Projeto acadêmico com uma API REST para cadastrar e consultar **Filmes**.

## Como executar

### Requisitos
- **Java 17+** (recomendado Java 21)
- **Maven 3.9+** (ou use o Maven Wrapper do projeto)

### Rodando com Maven Wrapper
No diretório do projeto (pasta que contém o `pom.xml`):

```bash
# Linux/macOS
./mvnw spring-boot:run

# Windows
mvnw.cmd spring-boot:run
```

A aplicação sobe por padrão em **http://localhost:8080**.

### Banco H2 em memória
A API usa **H2 (in‑memory)** configurado em `src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:h2:mem:filmes
    username: sa
  jpa:
    database-platform: org.hibernate.dialect.H2Dialect
  h2:
    console:
      enabled: true
      path: /h2-console
```

- Console do H2: **http://localhost:8080/h2-console**
- **JDBC URL**: `jdbc:h2:mem:filmes`
- **User**: `sa`
- **Password**: _(vazio)_

> Observação: por ser **em memória**, os dados são perdidos ao parar a aplicação.

---

## Modelo de dados (`Filmes`)

Campos principais da entidade:
- `id` (String, **UUID** gerado no backend)
- `nome` (String)
- `genero` (String)
- `duracao` (Integer, minutos)
- `ano` (Integer)

Exemplo de objeto:
```json
{
  "id": "7c1c6f1f-3c8e-4a41-9f2b-2b9a0b7f2c11",
  "nome": "Matrix",
  "genero": "Ficção Científica",
  "duracao": 136,
  "ano": 1999
}
```

---

## Rotas (Controllers)

Base path do recurso: **`/filmes`**

### 1) Criar filme
**POST** `/filmes`

**Request (JSON):**
```json
{
  "nome": "Matrix",
  "genero": "Ficção Científica",
  "duracao": 136,
  "ano": 1999
}
```

**Responses esperadas:**
- `201 Created` (ou `200 OK` dependendo da implementação) — filme criado.
- Em algumas versões o endpoint retorna o objeto salvo; em outras, sem corpo (void).

### 2) Buscar por ID
**GET** `/filmes/{id}`

**Response 200 (JSON):**
```json
{
  "id": "7c1c6f1f-3c8e-4a41-9f2b-2b9a0b7f2c11",
  "nome": "Matrix",
  "genero": "Ficção Científica",
  "duracao": 136,
  "ano": 1999
}
```

Possíveis respostas:
- `200 OK` — encontrado.
- `404 Not Found` — caso o ID não exista (se houver tratamento).
- `500 Internal Server Error` — se o código não tratar Optional adequadamente.

### 3) Atualizar por ID
**PUT** `/filmes/{id}`

**Request (JSON):**
```json
{
  "nome": "Matrix Reloaded",
  "genero": "Ficção Científica",
  "duracao": 138,
  "ano": 2003
}
```

Respostas:
- `200 OK` ou `204 No Content` — atualizado.
- `404 Not Found` — se não existir (dependendo do tratamento).

### 4) Excluir por ID
**DELETE** `/filmes/{id}`

Respostas:
- `204 No Content` — excluído.
- `404 Not Found` — se não existir (dependendo do tratamento).

### 5) Buscar por nome (lista)
**GET** `/filmes?nome={valor}`

Exemplo:
```
GET /filmes?nome=Matrix
```

**Response 200 (JSON):**
```json
[
  {
    "id": "7c1c6f1f-3c8e-4a41-9f2b-2b9a0b7f2c11",
    "nome": "Matrix",
    "genero": "Ficção Científica",
    "duracao": 136,
    "ano": 1999
  },
  {
    "id": "a22c9ebd-5f25-45a1-a9f1-d72f718a0b5a",
    "nome": "Matrix Reloaded",
    "genero": "Ficção Científica",
    "duracao": 138,
    "ano": 2003
  }
]
```
---

## Observações

- O ID é gerado como **UUID** no backend durante o `POST /filmes`.
- O banco é **H2 em memória** (dados não persistem entre execuções).
- Caso deseje respostas mais padronizadas (ex.: `201 Created` com corpo, `404` para não encontrado, mensagens de validação), adicione um **DTO com validação** e um `@RestControllerAdvice` para tratamento uniforme de erros.
