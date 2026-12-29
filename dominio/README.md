# Módulo `dominio`

Regras de negócio do AquaGestão em Java puro, sem frameworks.
Este módulo será reaproveitado pela API (Spring Boot) e pelo módulo legado (Servlet/JSP).

## Pré-requisitos

- JDK 25
- Maven 3.9 ou superior

Confira as versões com:

```
java -version
mvn -v
```

O `mvn -v` deve indicar `Java version: 25`.

## Estrutura

```
dominio/
├── pom.xml
└── src/
    ├── main/java/br/com/aquagestao/   código de produção
    └── test/java/br/com/aquagestao/   testes (JUnit 5)
```

## Como compilar e testar

Execute os comandos dentro da pasta `dominio/`:

| Comando | O que faz |
| --- | --- |
| `mvn compile` | compila o código |
| `mvn test` | compila e executa os testes |
| `mvn clean test` | apaga `target/` e testa do zero |
| `mvn package` | gera o `.jar` em `target/` |

O resultado esperado é `BUILD SUCCESS`, sem falhas nos testes.

## Como executar

```
mvn compile
java -cp target/classes br.com.aquagestao.dominio.Main
```
