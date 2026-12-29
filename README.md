# sfz-fila

Sus Fila Zero - Gerenciamento da lista de espera.

## Tecnologias

- Java 21
- Spring Boot 3.5
- Maven

## Estrutura

O código segue uma organização em camadas:

- `controller`: endpoints HTTP e fluxo MVC.
- `service`: regras de negócio.
- `repository`: acesso a dados.
- `domain`: modelos e conceitos do domínio.
- `dto`: objetos de entrada e saída da API.

## Executar

```bash
mvn spring-boot:run
```

O status da aplicação fica disponível em `GET /api/v1/status` e `GET /health`.

A documentação interativa da API fica disponível em `/swagger-ui/index.html`; a especificação OpenAPI em `/v3/api-docs`.

## Testes

```bash
mvn test
```
