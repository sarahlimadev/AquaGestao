# AquaGestão

Mini sistema comercial de saneamento, inspirado no domínio de sistemas como o GSAN: imóveis, ligações, hidrômetros, leituras, consumo, tarifas, faturamento e arrecadação.

Projeto de portfólio construído do zero para demonstrar os requisitos de uma vaga de estágio em desenvolvimento: Java, SQL, Spring Boot, tecnologias JEE legadas, frontend web, Android e boas práticas de engenharia.

## Objetivo

Simular o ciclo comercial de uma companhia de saneamento:

1. Cadastro de clientes e imóveis
2. Registro de leituras de hidrômetro (inclusive em campo, pelo celular)
3. Cálculo de consumo e da conta por tarifa progressiva
4. Faturamento mensal, pagamentos e consulta de débitos

As regras de negócio estão descritas em [`docs/glossario.md`](docs/glossario.md).

## Tecnologias

| Área | Tecnologias |
| --- | --- |
| Linguagem e build | Java 25, Maven |
| Banco de dados | PostgreSQL, Flyway |
| Backend | Spring Boot, Spring Data JPA (Hibernate), Bean Validation |
| Legado | Jakarta Servlet, JSP, JSTL, JDBC, Tomcat |
| Frontend | HTML5, CSS3, TypeScript, Vite |
| Mobile | Android, Kotlin, Jetpack Compose |
| Qualidade | JUnit 5, Mockito, JaCoCo, GitHub Actions |
| Processo | GitHub Projects (Kanban), Conventional Commits |

## Estrutura do repositório

```
AquaGestao/
├── dominio/    regras de negócio em Java puro
├── api/        API REST com Spring Boot
├── legado/     módulo Servlet + JSP
├── web/        frontend em TypeScript
├── mobile/     app Android de leitura em campo
├── db/         modelagem, scripts e consultas SQL
├── docs/       glossário, decisões e documentação
└── .github/    templates e workflows
```

Os módulos são criados ao longo do projeto.

## Status

Em desenvolvimento. Acompanhe o andamento no [board do projeto](https://github.com/users/sarahlimadev/projects/2).

## Como contribuir

Veja [`CONTRIBUTING.md`](CONTRIBUTING.md) para o padrão de branches, commits e pull requests.

## Licença

Distribuído sob a licença MIT. Veja [`LICENSE`](LICENSE).
