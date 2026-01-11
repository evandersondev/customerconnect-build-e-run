<h1 align="center">
  Customer Connect
</h1>

<p align="center">
 <img src="https://img.shields.io/static/v1?label=Social&message=@evandersondev&color=EA2027&labelColor=000000" alt="@evandersondev" />
 <img src="https://img.shields.io/static/v1?label=Tipo&message=Curso&color=EA2027&labelColor=000000" alt="Curso" />
</p>

API de clientes usando Java e Spring Boot, uma API desenvolvido no curso Formação Spring Boot da Build & Run para aprender as principais práticas para criação de backend.

## Tecnologias

- [Spring Boot](https://spring.io/projects/spring-boot)
- [Spring MVC](https://docs.spring.io/spring-framework/reference/web/webmvc.html)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [MySQL](https://spring.io/guides/gs/accessing-data-mysql)
- [Docker](https://www.docker.com/)

## Práticas adotadas

- API REST
- Consultas com Spring Data JPA
- Injeção de Dependências
- Docker

## Como Executar

- Clonar repositório git
- Construir o projeto:

```
$ ./mvnw clean package
```

- Executar a aplicação:

```
$ java -jar target/customerconnect-1.0.0.jar
```

A API poderá ser acessada em [localhost:8080](http://localhost:8080).

## API Endpoints

- Criar Cliente

```http
POST http://localhost:8080/customers
Content-Type: application/json

{
    "fullName": "Jane Doe",
    "cpf": "9934",
    "email": "jane@mail.com",
    "phoneNumber": "2233-4455"
}
```

<br>

- Listar Clientes
  > Paramentros: [int page, int pageSize, String orderBy, String cpf, String email]

```http
GET http://localhost:8080/customers
```

<br>

- Buscar Cliente por ID

```http
GET http://localhost:8080/customers/{id}
```

- Atualizar Cliente
  <br>

```http
PUT http://localhost:8080/customers
Content-Type: application/json

{
    "fullName": "Jane Doe",
    "email": "jane@mail.com",
    "phoneNumber": "2233-4455"
}
```

- Deletar Cliente por ID

```http
DELETE http://localhost:8080/customers/{id}
```
