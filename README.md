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

O endpoint inicial de status fica disponível em `GET /api/v1/status`.

## Testes

```bash
mvn test
```
