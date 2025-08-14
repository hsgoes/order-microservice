# Order Microservice

## Descrição

O **Order Microservice** é uma aplicação Java desenvolvida com **Spring Boot** que gerencia operações de apólices de seguros.

---

## Tecnologias utilizadas

- **Java 17**.
- **Spring Boot 3.5.4**.
- **Banco de dados Postgre**.
- **Kafka**.
- **MockServer**.
- **Maven**.
- **Docker**
---

## Arquitetura do Código

A aplicação segue a Arquitetura Hexagonal (Ports & Adapters), que separa claramente:

**Domínio** – regras de negócio puras, sem dependências externas.

**Ports** – interfaces que representam as portas de entrada e saída do domínio (ex.: repositórios, serviços externos).

**Adapters** – implementações concretas das portas, como bancos de dados, APIs externas, filas de mensagens ou controladores REST.

---

Dentro de um sistema orientado a eventos, a arquitetura hexagonal traz vantagens adicionais:

**Desacoplamento entre produtores e consumidores de eventos**: o domínio não precisa saber de quem está escutando os eventos, apenas emite através de portas.

**Facilidade de escalabilidade**: diferentes adapters podem processar eventos de forma independente, permitindo distribuir a carga entre microsserviços.

## Funcionalidades

1. Criação de apólices.
2. Cancelamento de apólices.
3. Busca de apólice pelo ID.
4. Busca de apólices por cliente.

---

## Observabilidade

A aplicação utiliza uma classe `RestLoggingAspect` com `Spring AOP` que:

- Intercepta todos os controllers anotados com `@RestController`.
- Loga **entrada da requisição**, **saída da resposta** e **erros**.
- Captura `x-correlation-id` ou gera um novo UUID.
- Usa `LogData` para logs estruturados (somente campos relevantes, sem valores nulos).

Exemplo de log:

```json
{
  "correlationId": "d706a1ad-c3bb-4f07-9ad3-72182c388aa2",
  "controller": "OrderController",
  "method": "createOrder",
  "request": {
    "productId": "123",
    "quantity": 2
  },
  "response": {
    "status": "CREATED",
    "orderId": "987"
  },
  "timestamp": "2025-08-14T17:39:33.227Z"
}
```

## Passos para execução Local

#### Pré Requisitos:
- **[Java JDK 17](https://www.oracle.com/java/technologies/javase-jdk17-downloads.html)** instalado.
- **[Docker](https://docs.docker.com/get-docker/)** instalado. 

### Infraestrutura Docker

O projeto possui um **docker-compose.yml** que sobe os serviços necessários para execução:

1. **Postgre**

2. **Kafka**

3. **MockServer**

Para subir tudo, execute o seguinte comando na raíz do projeto:

```bash
docker-compose up -d
```

Esse comando ira baixar as imagens necessárias (caso você ainda não tenha) e iniciar os containers em segundo plano.

### Build da aplicação

No diretório raiz do projeto, execute:

```bash
mvn clean package -DskipTests
```
Isso gera o arquivo executável **order-microservice-0.0.1-SNAPSHOT.jar** com todas as dependências necessárias no diretório **target/**.

Após ter o arquivo gerado, navegue até a pasta que contém o jar e então você pode executar a aplicação com o seguinte comando:

```bash
java -jar order-microservice-0.0.1-SNAPSHOT.jar
```

**Obs**: Se prontifique de ter todos os serviços necessários rodando, como o banco de dados Postgre e o Kafka, para que a aplicação funcione corretamente.
