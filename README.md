# Simple API Java

API REST de cadastro de produtos (CRUD) feita em Java 21 com Spring Boot 3, Spring Data JPA e MySQL. Projeto acadêmico da FIAP, organizado em camadas (controller, service e repository) e com DTOs para entrada e saída de dados.

## Tecnologias

- Java 21 e Maven
- Spring Boot 3.2 e Spring Data JPA
- MySQL
- ModelMapper e Lombok
- Swagger/OpenAPI para documentação
- JUnit, Mockito e MockMvc para testes
- Docker e Docker Compose

## Endpoints

| Método | Rota | Descrição |
| --- | --- | --- |
| GET | `/produtos` | Lista todos os produtos |
| GET | `/produtos/{id}` | Busca um produto pelo id |
| POST | `/produtos` | Cria um produto |
| PUT | `/produtos/{id}` | Atualiza um produto existente |
| DELETE | `/produtos/{id}` | Remove um produto |

Quando o `id` informado não existe, a API responde com `404 Not Found`.

Exemplo de corpo para criar ou atualizar:

```json
{ "nome": "Maçã" }
```

## Pré-requisitos

- Java 21
- Git
- Docker

## Build e execução

```sh
docker compose up --build
```

A API sobe em http://localhost:8080. O Docker Compose aguarda o MySQL ficar pronto antes de iniciar a aplicação.

## Testes unitários (validação)

```sh
./mvnw test
```

No Windows (PowerShell), use `.\mvnw.cmd test`. É necessário ter a variável `JAVA_HOME` apontando para o JDK 21.

## Documentação online (OpenAPI)

http://localhost:8080/swagger-ui/index.html

![Swagger UI](/assets/images/swagger.png)

## Origem do projeto

Projeto criado a partir de um código base fornecido em atividade da FIAP. O histórico de commits preserva os autores originais.

Alterações feitas por mim:

- Correção do tratamento de erro: `GET`, `PUT` e `DELETE` agora respondem `404` quando o produto não existe (antes o `throw` não era executado).
- Correção do `PUT`, que passa a atualizar o produto do `id` informado na URL.
- Testes de controller com JUnit, Mockito e MockMvc.
- `healthcheck` do MySQL no Docker Compose, para a API só iniciar depois que o banco estiver pronto.
- Reescrita do README.