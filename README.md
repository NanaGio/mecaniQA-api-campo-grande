# MecâniQA API

API REST da MecâniQA em Java 21, Spring Boot e Spring Data JPA, com MySQL como banco de dados. A persistência é feita por entidades JPA e interfaces `JpaRepository`; a aplicação não usa repositórios JDBC manuais.

## Requisitos

- JDK 21
- MySQL 8
- PowerShell ou Git Bash para executar os comandos

## Configurar o banco

O script DDL está em [`src/script_mecaniqa.sql`](src/script_mecaniqa.sql). Ele cria o banco `mecaniqa`. A configuração da aplicação usa `localhost:3306`; confirme que o serviço MySQL está ativo nessa porta.

A aplicação lê as credenciais pelas variáveis de ambiente:

| Variável | Valor usado |
| --- | --- |
| `DB_USER` | `root`, se não definida |
| `DB_PASSWORD` | Obrigatória, sem valor padrão |

No PowerShell, antes de iniciar a API:

```powershell
$env:DB_USER = "root"
$env:DB_PASSWORD = "sua_senha"
```

No IntelliJ, defina as mesmas variáveis em **Run/Debug Configurations → Environment variables** da configuração `ApiApplication`.

## Executar a API

No PowerShell, na pasta do projeto:

```powershell
.\gradlew.bat bootRun
```

A API fica disponível em `http://localhost:8081`. O MySQL precisa estar rodando antes da inicialização para o Hibernate obter a conexão e configurar o dialeto.

## Organização

- `controllers`: endpoints REST e conversão de entrada/saída por DTOs.
- `service`: validações e regras de negócio; operações de escrita usam `@Transactional`.
- `repository`: interfaces Spring Data JPA que estendem `JpaRepository`.
- `model`: entidades JPA e enumerações.
- `DTO`: objetos de entrada e saída da API.
- `mappers`: conversão entre entidades e DTOs, registrados como componentes Spring.
- `exception`: exceções de domínio e respostas padronizadas via `@RestControllerAdvice`.

O fluxo de uma requisição é `Controller → Service → Repository → MySQL`. O Hibernate faz o mapeamento entre entidades e tabelas.

## Exercitar os endpoints

A sequência CRUD está em [`postman/mecaniqa-crud.sh`](postman/mecaniqa-crud.sh). Execute-a no Git Bash ou WSL:

```bash
bash postman/mecaniqa-crud.sh
```

O script solicita os IDs das respostas de criação. Digite o ID correspondente de cada POST para que atualizações e exclusões atinjam o registro criado nesse teste.
