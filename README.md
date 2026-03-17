# API Biblioteca

API REST desenvolvida com Spring Boot para gerenciamento de dados da biblioteca.

## Tecnologias

- Java 17 (configurado atualmente no projeto)
- Spring Boot 3.1.5
- Maven
- MySQL

## Estrutura do Projeto

```text
src/main/java/br/com/mesttra
  |- config
  |- controller
  |- dao
  |- model
  |- service
  |- Main.java
```

## Pré-requisitos

- JDK 17+ instalado
- Maven 3.9+
- MySQL em execução

## Configuração

As propriedades principais estão em `src/main/resources/application.properties`:

- `server.port=8080`
- `spring.application.name=agenda`
- `app.datasource.url=jdbc:mysql://localhost:3306/db_biblioteca`
- `app.datasource.username=root`
- `app.datasource.password=157157`
- `app.datasource.driver-class-name=com.mysql.cj.jdbc.Driver`

## Como executar

Na raiz do projeto:

```bash
mvn clean spring-boot:run
```

A API ficará disponível em:

```text
http://localhost:8080
```

## Build do projeto

```bash
mvn clean package
```

## Endpoints

### Alunos (`/alunos`)

- `GET /alunos/` - lista todos
- `GET /alunos/id/{id}` - busca por ID
- `GET /alunos/nome/{nome}` - busca por nome
- `POST /alunos/` - cria aluno
- `PUT /alunos/id/{id}` - atualiza aluno
- `DELETE /alunos/id/{id}` - remove aluno

### Autor (`/autor`)

- `GET /autor/` - lista todos
- `GET /autor/id/{id}` - busca por ID
- `GET /autor/autor/{autor}` - busca por nome do autor
- `POST /autor/criar` - cria autor
- `PUT /autor/id/{id}` - atualiza autor
- `DELETE /autor/id/{id}` - remove autor

### Categoria (`/categoria`)

- `GET /categoria/` - lista todas
- `GET /categoria/id/{id}` - busca por ID
- `GET /categoria/categoria/{categoria}` - busca por nome da categoria
- `POST /categoria/criar` - cria categoria
- `PUT /categoria/id/{id}` - atualiza categoria
- `DELETE /categoria/id/{id}` - remove categoria

### Editora (`/editora`)

- `GET /editora/` - lista todas
- `GET /editora/id/{id}` - busca por ID
- `GET /editora/editora/{nome}` - busca por nome
- `POST /editora/criar` - cria editora
- `PUT /editora/id/{id}` - atualiza editora
- `DELETE /editora/id/{id}` - remove editora

## Códigos de resposta (padrão)

- `200 OK` para consultas e atualizações bem-sucedidas
- `201 Created` em alguns endpoints de criação
- `204 No Content` para remoções bem-sucedidas
- `404 Not Found` quando o recurso não é encontrado
- `409 Conflict` quando há conflito (ex.: erro de integridade no banco)

## Observações

- O arquivo `pom.xml` usa `artifactId` como `agenda`, embora o projeto represente uma API de biblioteca.
- Existem diferenças de padrão entre os endpoints (por exemplo, `POST /alunos/` e `POST /autor/criar`). Se quiser, isso pode ser padronizado em uma próxima etapa.
