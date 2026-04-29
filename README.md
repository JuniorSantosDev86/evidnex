# EvidNex

EvidNex é um SaaS de central de evidências operacionais para registrar, organizar, provar e compartilhar combinados, aprovações, mudanças de escopo, entregas e aceites em dossiês profissionais.

Este repositório está na Sprint 1: fundação técnica do monorepo.

## Stack da Sprint 1

- Backend: Java 21, Spring Boot, Maven, Spring Web, Spring Data JPA, Validation, PostgreSQL Driver e Flyway.
- Frontend: Angular, TypeScript, Angular Router e HttpClient.
- Banco local: PostgreSQL.
- Infra local: Docker Compose.

## Pré-requisitos

- Java 21.
- Node.js e npm.
- Docker.
- Docker Compose.

O projeto inclui Maven Wrapper em `backend/mvnw`, então Maven global não é obrigatório.

## Variáveis de ambiente

Crie o arquivo local a partir do exemplo:

```bash
cp .env.example .env
```

A senha em `.env.example` é apenas didática para ambiente local. Troque todas as credenciais em qualquer ambiente real.

## Rodar com Docker Compose

```bash
docker compose up --build
```

Serviços esperados:

- Frontend: http://localhost:4200
- Backend: http://localhost:8080
- PostgreSQL: localhost:5432

## Rodar o backend localmente

Suba um PostgreSQL local com os dados do `.env` ou use apenas o serviço de banco do Compose:

```bash
docker compose up postgres
```

Em outro terminal:

```bash
cd backend
./mvnw spring-boot:run
```

Health check:

```bash
curl http://localhost:8080/api/health
```

Resposta esperada:

```json
{
  "status": "UP",
  "service": "evidnex-backend",
  "environment": "local"
}
```

## Rodar o frontend localmente

```bash
cd frontend
npm install
npm start
```

Acesse:

```text
http://localhost:4200
```

## Builds

Backend:

```bash
cd backend
./mvnw test
./mvnw verify
```

Frontend:

```bash
cd frontend
npm install
npm run build
```

## Entregue na Sprint 1

- Backend Spring Boot base em Java 21.
- Endpoint `GET /api/health`.
- Configuração de PostgreSQL por variáveis de ambiente.
- Flyway com migration inicial técnica sem tabelas de domínio.
- Tratamento global de erros com resposta padronizada em PT-BR.
- Frontend Angular com rota inicial.
- Service HTTP base para consultar o health check.
- Estados simples de carregamento, sucesso e erro.
- Docker Compose com PostgreSQL, backend e frontend.
- `.env.example` atualizado sem segredos reais.
- Instruções reais de execução local.

## Ainda não implementado

- Cadastro, login, sessão ou JWT.
- Workspace funcional.
- Clientes, casos, eventos, anexos, aceite público ou PDF.
- Dashboard real.
- Planos, cobrança ou permissões complexas.
- IA, OCR, WhatsApp, Gmail ou integrações externas.
- Microsserviços.
