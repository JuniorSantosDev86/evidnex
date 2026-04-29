# EvidNex

EvidNex é um SaaS de central de evidências operacionais para registrar, organizar, provar e compartilhar combinados, aprovações, mudanças de escopo, entregas e aceites em dossiês profissionais.

Este repositório está na Sprint 2: autenticação, usuário e workspace.

## Stack Atual

- Backend: Java 21, Spring Boot, Maven, Spring Web, Spring Security, Spring Data JPA, Validation, PostgreSQL Driver e Flyway.
- Frontend: Angular, TypeScript, Angular Router, Reactive Forms e HttpClient.
- Banco local: PostgreSQL.
- Infra local: Docker Compose.

## Pré-requisitos

- Java 21.
- Node.js e npm.
- Docker.
- Docker Compose.

O projeto inclui Maven Wrapper em `backend/mvnw`, então Maven global não é obrigatório.

## Variáveis de Ambiente

Crie o arquivo local a partir do exemplo:

```bash
cp .env.example .env
```

A senha e o segredo JWT em `.env.example` são apenas didáticos para ambiente local. Troque todas as credenciais e secrets em qualquer ambiente real.

Variáveis JWT:

- `JWT_SECRET`: segredo usado para assinar tokens. Deve ser forte em ambientes reais.
- `JWT_EXPIRATION_MINUTES`: tempo de expiração do token em minutos.
- `JWT_ISSUER`: emissor esperado do token.

## Rodar com Docker Compose

```bash
docker compose up --build
```

Serviços esperados:

- Frontend: http://localhost:4200
- Backend: http://localhost:8080
- PostgreSQL: localhost:5432

## Rodar o Backend Localmente

Suba um PostgreSQL local com os dados do `.env` ou use apenas o serviço de banco do Compose:

```bash
docker compose up postgres
```

Em outro terminal:

```bash
cd backend
./mvnw spring-boot:run
```

## Rodar o Frontend Localmente

```bash
cd frontend
npm install
npm start
```

Acesse:

```text
http://localhost:4200
```

## Endpoints

Health check:

```bash
curl http://localhost:8080/api/health
```

Cadastro:

```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"name":"Ana Silva","email":"ana@example.com","password":"senha-segura"}'
```

Login:

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"ana@example.com","password":"senha-segura"}'
```

Dados do usuário autenticado:

```bash
curl http://localhost:8080/api/me \
  -H "Authorization: Bearer SEU_TOKEN"
```

Logout:

```bash
curl -X POST http://localhost:8080/api/auth/logout
```

Nesta sprint, o logout com JWT simples é local no frontend: o token é removido do navegador. O backend retorna sucesso técnico e não mantém blacklist de token. Refresh token e blacklist ficam fora da Sprint 2.

## Rotas Frontend

- `/`: tela técnica de status da API.
- `/register`: cadastro.
- `/login`: login.
- `/app`: rota privada técnica inicial.

## Builds e Testes

Backend:

```bash
cd backend
./mvnw test
./mvnw verify
```

Frontend:

```bash
cd frontend
npm test
npm run build
```

## Entregue na Sprint 2

- Spring Security configurado.
- BCrypt para hash de senha.
- JWT simples com expiração configurável.
- Cadastro de usuário.
- Login com emissão de token.
- Criação automática de workspace no cadastro.
- Associação do usuário inicial ao workspace como `OWNER`.
- Endpoint `GET /api/me`.
- Logout local no frontend.
- Guard de rota privada.
- Interceptor HTTP para `Authorization: Bearer`.
- Telas simples de cadastro e login.
- Migration `V2__create_auth_and_workspace_tables.sql`.
- Roadmap operacional com Sprint 9 de Trust, Legal, Segurança Operacional e LGPD antes do beta.

## Ainda Não Implementado

- Clientes, casos, eventos, anexos, aceite público ou PDF.
- Dashboard real.
- Planos, cobrança ou permissões complexas.
- Múltiplos workspaces funcionais.
- Convite de membros.
- Recuperação de senha por e-mail.
- Confirmação de e-mail.
- OAuth social ou login com Google.
- Refresh token complexo ou blacklist de JWT.
- IA, OCR, WhatsApp, Gmail ou integrações externas.
- Microsserviços.
