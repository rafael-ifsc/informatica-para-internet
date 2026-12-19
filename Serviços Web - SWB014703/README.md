# Serviços Web

Projetos e atividades da disciplina **Serviços Web (SWB014703)** do curso Técnico em Informática para Internet — IFSC.

![Java](https://img.shields.io/badge/Java_17-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?logo=springboot&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?logo=apachemaven&logoColor=white)
![Postman](https://img.shields.io/badge/Postman-FF6C37?logo=postman&logoColor=white)

## Conteúdo

| Pasta | Descrição | Tecnologias |
|---|---|---|
| [`projetos/mm1-lavacao-api-spring`](projetos/mm1-lavacao-api-spring) | API REST para cadastro de clientes, marcas, modelos, cores e veículos de uma lavação | Java 17, Spring Boot, JPA, H2/MySQL |
| [`docs`](docs) | Atividades complementares e relatório do MM1 (`.docx`) | — |

## Como executar a API

Pré-requisito: JDK 17+ e Maven.

```bash
cd projetos/mm1-lavacao-api-spring
mvn spring-boot:run
```

A API fica disponível em `http://localhost:8080`. A coleção do Postman com todas as requisições está em `projetos/mm1-lavacao-api-spring/Lavacao-API.postman_collection.json`. Mais detalhes no README do projeto.

## Estrutura

```
.
├── projetos/   # entregas "Mão na Massa" (MM)
└── docs/       # relatórios e atividades em .docx
```

## Sobre

Repositório criado para organizar e documentar minha evolução no curso técnico do [IFSC](https://www.ifsc.edu.br/).
