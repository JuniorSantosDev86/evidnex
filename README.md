# EvidNex

EvidNex é um SaaS de central de evidências operacionais para registrar, organizar, provar e compartilhar combinados, aprovações, mudanças de escopo, entregas e aceites em dossiês profissionais.

Este repositório está na Sprint 3: clientes e casos.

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

Criar cliente:

```bash
curl -X POST http://localhost:8080/api/clients \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer SEU_TOKEN" \
  -d '{"name":"Cliente Exemplo","email":"cliente@example.com","phone":"(11) 99999-9999","document":"opcional","notes":"opcional"}'
```

Listar clientes do workspace autenticado:

```bash
curl http://localhost:8080/api/clients \
  -H "Authorization: Bearer SEU_TOKEN"
```

Detalhar cliente:

```bash
curl http://localhost:8080/api/clients/CLIENT_ID \
  -H "Authorization: Bearer SEU_TOKEN"
```

Editar cliente:

```bash
curl -X PUT http://localhost:8080/api/clients/CLIENT_ID \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer SEU_TOKEN" \
  -d '{"name":"Cliente Editado","email":"cliente.editado@example.com","phone":"(11) 98888-8888","document":"opcional","notes":"observacao atualizada"}'
```

Criar caso:

```bash
curl -X POST http://localhost:8080/api/cases \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer SEU_TOKEN" \
  -d '{"clientId":"CLIENT_ID","title":"Projeto Exemplo","description":"Descrição opcional"}'
```

Listar casos do workspace autenticado:

```bash
curl http://localhost:8080/api/cases \
  -H "Authorization: Bearer SEU_TOKEN"
```

Detalhar caso:

```bash
curl http://localhost:8080/api/cases/CASE_ID \
  -H "Authorization: Bearer SEU_TOKEN"
```

Editar caso:

```bash
curl -X PUT http://localhost:8080/api/cases/CASE_ID \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer SEU_TOKEN" \
  -d '{"clientId":"CLIENT_ID","title":"Projeto Editado","description":"Descrição atualizada","status":"IN_PROGRESS"}'
```

Arquivar caso:

```bash
curl -X POST http://localhost:8080/api/cases/CASE_ID/archive \
  -H "Authorization: Bearer SEU_TOKEN"
```

Reabrir caso:

```bash
curl -X POST http://localhost:8080/api/cases/CASE_ID/reopen \
  -H "Authorization: Bearer SEU_TOKEN"
```

## Rotas Frontend

- `/`: tela técnica de status da API.
- `/register`: cadastro.
- `/login`: login.
- `/app`: entrada privada com navegação simples.
- `/app/clients`: listagem de clientes.
- `/app/clients/new`: criação de cliente.
- `/app/clients/:id`: detalhe de cliente.
- `/app/clients/:id/edit`: edição de cliente.
- `/app/cases`: listagem de casos.
- `/app/cases/new`: criação de caso.
- `/app/cases/:id`: detalhe de caso com timeline vazia.
- `/app/cases/:id/edit`: edição de caso.

## Teste Manual da Sprint 3

Fluxo sugerido:

1. Cadastre um usuário em `/register`.
2. Acesse `/app` e confirme que a área privada carrega os dados da sessão.
3. Acesse `/app/clients` e confirme o estado vazio de clientes.
4. Crie um cliente em `/app/clients/new`.
5. Abra o detalhe do cliente e edite seus dados.
6. Acesse `/app/cases` e confirme o estado vazio de casos.
7. Crie um caso em `/app/cases/new` usando o cliente criado.
8. Abra o detalhe do caso e confirme a mensagem: `Eventos serão registrados na próxima etapa.`
9. Edite o caso e altere o status.
10. Arquive o caso e depois reabra.
11. Para validar isolamento por workspace, crie um segundo usuário e tente acessar IDs do primeiro usuário via API; a resposta esperada é bloqueio por autenticação/workspace.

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

## Entregue na Sprint 3

- Migration `V3__create_clients_and_cases_tables.sql`.
- Entidade `Client`.
- Entidade `CaseFile`.
- Status de caso: `OPEN`, `IN_PROGRESS`, `WAITING_CLIENT`, `WAITING_APPROVAL`, `IN_DISPUTE`, `RESOLVED`, `ARCHIVED`.
- Endpoints privados de clientes.
- Endpoints privados de casos.
- Arquivamento e reabertura de caso.
- Isolamento obrigatório por workspace em clientes e casos.
- Validação para impedir caso com cliente de outro workspace.
- Telas privadas de clientes.
- Telas privadas de casos.
- Detalhe de caso com timeline vazia orientando a próxima sprint.
- Testes mínimos de backend para clientes, casos e isolamento por workspace.
- Testes mínimos de frontend para renderização das novas telas.

## Ainda Não Implementado

- Eventos reais, anexos, aceite público ou PDF.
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
