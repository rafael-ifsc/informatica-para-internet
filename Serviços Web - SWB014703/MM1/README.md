# Mão na Massa 1

API REST em Spring Boot para cadastro de clientes, marcas, modelos, cores e veículos de uma lavação.

## Tecnologias

- Java 17
- Spring Boot 3.3.4 (Web, Data JPA, Validation)
- H2 em memória (padrão) ou MySQL
- Maven

## Arquivos da entrega

- `script_banco.sql`: script MySQL que cria o banco `api_lavacao`, as tabelas e as chaves estrangeiras
- `Requisicoes_API.docx`: telas capturadas das requisições feitas a cada endpoint, com o tipo da requisição e a explicação do resultado
- `Lavacao-API.postman_collection.json`: coleção do Postman com todas as requisições de teste

## Como executar

Pré-requisito: JDK 17 ou superior.

**Pela IDE** (IntelliJ, NetBeans ou VS Code com o Extension Pack for Java): abra a pasta do projeto, espere as dependências serem baixadas e execute a classe `LavacaoApiApplication`.

**Pelo terminal** (precisa do Maven instalado), dentro da pasta do projeto:

```bash
mvn spring-boot:run
```

Ou gerando o jar:

```bash
mvn clean package
java -jar target/lavacao-api-0.0.1-SNAPSHOT.jar
```

A API está no ar quando aparece no console `Tomcat started on port 8080`. O endereço base é `http://localhost:8080`.

### Console do H2

- Endereço: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:api_lavacao`
- Usuário: `sa`
- Senha: em branco

As tabelas são criadas a partir das entidades sempre que a aplicação inicia. Como o banco fica em memória, os dados são apagados ao encerrar e os ids voltam a começar do 1.

### Usando MySQL

1. Execute o `script_banco.sql`, que cria o banco `api_lavacao` e as tabelas.
2. Adicione a dependência no `pom.xml`:

```xml
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <scope>runtime</scope>
</dependency>
```

3. No `application.properties`, troque as configurações do datasource por:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/api_lavacao?useSSL=false&serverTimezone=America/Sao_Paulo&allowPublicKeyRetrieval=true
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.datasource.username=root
spring.datasource.password=root
spring.jpa.hibernate.ddl-auto=update
```

## Modelo de dados

| Entidade | Atributos |
| --- | --- |
| Marca | id, nome |
| Modelo | id, descricao, categoria (ECategoria), marca (ManyToOne), motor |
| Motor | potencia, tipoCombustivel (ETipoCombustivel) |
| Cor | id, nome |
| Cliente | id, nome, celular, email, dataCadastro |
| Veiculo | id, placa, observacoes, cor (ManyToOne), modelo (ManyToOne), proprietario (ManyToOne com Cliente) |

O Motor é uma composição de Modelo, por isso foi mapeado com `@Embeddable`: seus campos ficam na própria tabela `modelo`.

Valores aceitos nos enums:

- ECategoria: `PEQUENO`, `MEDIO`, `GRANDE`, `MOTO`, `PADRAO` (usado quando a categoria não é informada)
- ETipoCombustivel: `GASOLINA`, `ETANOL`, `FLEX`, `DIESEL`, `GNV`, `OUTRO`

## Endpoints

Cada recurso tem o mesmo conjunto de operações:

| Método | Rota | Ação | Retorno |
| --- | --- | --- | --- |
| POST | `/{recurso}` | cria | 201 |
| GET | `/{recurso}` | lista todos | 200 |
| GET | `/{recurso}/{id}` | consulta por id | 200 ou 404 |
| PUT | `/{recurso}/{id}` | atualiza | 200 ou 404 |
| DELETE | `/{recurso}/{id}` | remove | 204, 404 ou 409 |

Recursos: `clientes`, `marcas`, `cores`, `modelos` e `veiculos`.

Dados inválidos (campo obrigatório vazio, e-mail inválido, enum inexistente) retornam 400. Placa repetida retorna 409. Tentar remover um registro que ainda é usado por outro (por exemplo, uma marca que tem modelos) também retorna 409.

Em modelo e veículo, as associações são enviadas só com o id, e o registro referenciado precisa existir. Se `dataCadastro` não for enviada no cliente, é usada a data do dia.

## Testes

As requisições abaixo são as mesmas da coleção do Postman (importe `Lavacao-API.postman_collection.json`; a variável `baseUrl` já vem como `http://localhost:8080`). Execute na ordem: os cadastros primeiro, porque o modelo depende da marca e o veículo depende do modelo, da cor e do cliente, e as remoções por último, começando pelo veículo.

Os ids usados são sempre 1, o que funciona com a API recém-iniciada. Se precisar refazer os testes, reinicie a aplicação para zerar o banco.

### Cliente

```http
POST http://localhost:8080/clientes

{ "nome": "Maria Silva", "celular": "48999990000", "email": "maria@email.com" }
```

Esperado: `201 Created`, com o cliente criado, o id gerado e a data de cadastro do dia.

```http
GET http://localhost:8080/clientes
```

Esperado: `200 OK`, com a lista de clientes.

```http
GET http://localhost:8080/clientes/1
```

Esperado: `200 OK`, com os dados do cliente 1.

```http
PUT http://localhost:8080/clientes/1

{ "nome": "Maria Silva Souza", "celular": "48988887777", "email": "maria.souza@email.com", "dataCadastro": "2026-10-01" }
```

Esperado: `200 OK`, com o cliente atualizado.

### Marca

```http
POST http://localhost:8080/marcas

{ "nome": "Chevrolet" }
```

Esperado: `201 Created`.

```http
GET http://localhost:8080/marcas
```

Esperado: `200 OK`, com a lista de marcas.

```http
GET http://localhost:8080/marcas/1
```

Esperado: `200 OK`, com os dados da marca 1.

```http
PUT http://localhost:8080/marcas/1

{ "nome": "GM Chevrolet" }
```

Esperado: `200 OK`, com a marca atualizada.

### Cor

```http
POST http://localhost:8080/cores

{ "nome": "Prata" }
```

Esperado: `201 Created`.

```http
GET http://localhost:8080/cores
```

Esperado: `200 OK`, com a lista de cores.

```http
GET http://localhost:8080/cores/1
```

Esperado: `200 OK`, com os dados da cor 1.

```http
PUT http://localhost:8080/cores/1

{ "nome": "Prata Metálico" }
```

Esperado: `200 OK`, com a cor atualizada.

### Modelo

```http
POST http://localhost:8080/modelos

{
  "descricao": "Onix",
  "categoria": "MEDIO",
  "marca": { "id": 1 },
  "motor": { "potencia": 116, "tipoCombustivel": "FLEX" }
}
```

Esperado: `201 Created`, com a marca completa e o motor na resposta.

```http
GET http://localhost:8080/modelos
```

Esperado: `200 OK`, com a lista de modelos.

```http
GET http://localhost:8080/modelos/1
```

Esperado: `200 OK`, com os dados do modelo 1.

```http
PUT http://localhost:8080/modelos/1

{
  "descricao": "Onix Plus",
  "categoria": "MEDIO",
  "marca": { "id": 1 },
  "motor": { "potencia": 116, "tipoCombustivel": "FLEX" }
}
```

Esperado: `200 OK`, com o modelo atualizado.

### Veículo

```http
POST http://localhost:8080/veiculos

{
  "placa": "ABC1D23",
  "observacoes": "Arranhão na porta traseira",
  "modelo": { "id": 1 },
  "cor": { "id": 1 },
  "proprietario": { "id": 1 }
}
```

Esperado: `201 Created`, com o modelo, a cor e o proprietário completos na resposta.

```http
GET http://localhost:8080/veiculos
```

Esperado: `200 OK`, com a lista de veículos.

```http
GET http://localhost:8080/veiculos/1
```

Esperado: `200 OK`, com os dados do veículo 1.

```http
PUT http://localhost:8080/veiculos/1

{
  "placa": "ABC1D23",
  "observacoes": "Lavação completa + cera",
  "modelo": { "id": 1 },
  "cor": { "id": 1 },
  "proprietario": { "id": 1 }
}
```

Esperado: `200 OK`, com o veículo atualizado.

### Remoções

Execute nesta ordem:

```http
DELETE http://localhost:8080/veiculos/1
DELETE http://localhost:8080/modelos/1
DELETE http://localhost:8080/marcas/1
DELETE http://localhost:8080/cores/1
DELETE http://localhost:8080/clientes/1
```

Esperado: `204 No Content` em todas. Se a ordem for invertida, por exemplo removendo a marca antes do modelo, a API devolve `409 Conflict`.
