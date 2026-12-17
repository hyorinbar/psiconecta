# PsiConecta

Aplicação desktop (Java Swing + Spring Boot) que conecta **pacientes** e **psicólogos**.
O paciente registra como está se sentindo no dia a dia e o psicólogo acompanha esses
registros, desde que exista um **vínculo ativo** entre os dois.

Projeto acadêmico — IFBA.

## Funcionalidades

- **Login e cadastro** de usuários (senha criptografada com BCrypt). Uma mesma conta pode ter perfil de paciente, de psicólogo ou dos dois.
- **Busca de psicólogos** por nome e **solicitação de vínculo** pelo paciente.
- **Gestão de vínculos** pelo psicólogo: aceitar, recusar e encerrar.
- **Registro de humor** (CRUD): o paciente cria, lista, edita e exclui os próprios registros.
- **Acompanhamento**: o psicólogo vê os registros de pacientes com vínculo ativo.

## Tecnologias

Java 25 · Spring Boot 4.2 · Spring Data JPA · Hibernate · PostgreSQL · Flyway ·
Lombok (`@Getter`, `@Setter`, `@RequiredArgsConstructor`, `@Slf4j`) · Spring Security Crypto (BCrypt) ·
JUnit 5 · Swing (NetBeans GUI Builder)

## Arquitetura

Cada módulo (`usuario`, `vinculo`, `registrohumor`) segue as mesmas camadas, sempre
acessadas por **interface** (princípios D e I do SOLID):

```
view  ->  controller (IController)  ->  service (IService)  ->  dao (IDao)  ->  repository (Spring Data JPA)
```

| Camada | Responsabilidade |
|---|---|
| `view` | Telas Swing. Só coletam dados e mostram mensagens. |
| `controller` | Ponte entre a tela e o service. |
| `service` | Regras de negócio, validações, transações e logs. Lança `NegocioException`. |
| `dao` | Interface com as operações de persistência que o service precisa. |
| `repository` | `JpaRepository` que implementa o `dao` (o Spring gera o código). |
| `entity` | Entidades JPA. Todas herdam de `PersistenceEntity` (id). |

O pacote `infrastructure` guarda o que é comum: `PersistenceEntity`, `NegocioException` e `CpfValidador`.

## Modelo de dados e relações

| Relação | Tipo JPA |
|---|---|
| `Paciente` → `Usuario` | `@OneToOne` |
| `Psicologo` → `Usuario` | `@OneToOne` |
| `Vinculo` → `Paciente` | `@ManyToOne` |
| `Vinculo` → `Psicologo` | `@ManyToOne` |
| `RegistroHumor` → `Paciente` | `@ManyToOne` |

O esquema é criado pelas migrations do Flyway em `src/main/resources/db/migration`
(`ddl-auto=validate`: o Hibernate só confere, nunca altera o banco).

## Como executar

**Pré-requisitos:** JDK 25, PostgreSQL.

1. Crie o banco:
   ```sql
   CREATE DATABASE psiconecta_bd;
   ```
2. Ajuste usuário e senha em `src/main/resources/application.properties` se forem diferentes de `postgres` / `123456`.
3. Execute:
   ```bash
   ./mvnw spring-boot:run
   ```
   As tabelas são criadas pelo Flyway na primeira execução e a tela de login abre em seguida.

> Contas criadas antes da criptografia de senha (BCrypt) deixam de funcionar no login. Apague-as ou cadastre novamente.

## Testes

```bash
./mvnw test
```

Os testes de service usam DAOs falsos em memória (rápidos, sem banco). O `UsuarioIDaoTest`
e o `PsiconectaApplicationTests` sobem o Spring e precisam do PostgreSQL ligado.

## Fluxo de trabalho no Git

- `main`: sempre estável.
- Uma branch por funcionalidade: `feat/nome-da-funcionalidade`, `fix/nome-do-ajuste`.
- Integração por **Pull Request** com revisão de outro integrante.
- Commits no padrão `feat:`, `fix:`, `test:`, `docs:`, `refactor:`.

## Equipe

- Maria Eduarda Sodré de Araújo
- Diego
