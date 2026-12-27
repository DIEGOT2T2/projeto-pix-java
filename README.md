# Projeto PIX em Java

API REST de cadastro de chaves PIX, criada por **Diego Silva Alves Cardoso** a partir do case do Itaú.

## O que a API faz

- **Cadastrar** chave PIX (CPF, CNPJ, e-mail, celular ou aleatória), com validação do formato de cada tipo
- **Consultar** uma chave pelo id ou listar as chaves de uma conta (agência + número)
- **Alterar** os dados da conta e do correntista de uma chave ativa
- **Inativar** uma chave (exclusão lógica, guardando a data de inativação)

Regras de negócio: chave duplicada é recusada, limite de 5 chaves ativas por conta, chave inativada não pode ser alterada nem inativada de novo. Erros voltam com o status HTTP correto (400, 404 ou 422) e mensagem em português.

## Tecnologias

- Java 21 + Spring Boot 3 (Web, Data JPA, Validation)
- Banco H2 em memória (troca fácil para PostgreSQL)
- Lombok, Swagger (Springdoc OpenAPI)
- Testes unitários com JUnit 5 e Mockito
- Arquitetura em camadas: controller, service, repository e DTOs

## Como rodar

Pré-requisitos: JDK 21 e Maven (ou o wrapper do IntelliJ/VS Code).

```bash
mvn spring-boot:run
```

A API sobe em `http://localhost:8080`. Documentação interativa (Swagger): `http://localhost:8080/swagger-ui.html`. Console do H2: `http://localhost:8080/h2-console` (JDBC URL `jdbc:h2:mem:pixdb`, usuário `sa`, sem senha).

## Exemplos de uso

Cadastrar uma chave de e-mail:

```bash
curl -X POST http://localhost:8080/chaves-pix \
  -H "Content-Type: application/json" \
  -d '{
    "tipoChave": "EMAIL",
    "valorChave": "diego@email.com",
    "tipoConta": "CORRENTE",
    "agencia": "0001",
    "numeroConta": "12345-6",
    "nomeCorrentista": "Diego",
    "sobrenomeCorrentista": "Cardoso"
  }'
```

Consultar as chaves de uma conta:

```bash
curl "http://localhost:8080/chaves-pix?agencia=0001&numeroConta=12345-6"
```

Inativar uma chave:

```bash
curl -X DELETE http://localhost:8080/chaves-pix/{id}
```

## Testes

```bash
mvn test
```
