# Roadmap Operacional EvidNex

Este roadmap organiza a evolucao operacional do EvidNex mantendo o foco do produto: registrar, organizar, provar e compartilhar evidencias operacionais.

## Sprint 0 — Preparacao e Monorepo

Objetivo: preparar a estrutura inicial do repositorio, documentacao base, monorepo e alinhamento tecnico do produto.

## Sprint 1 — Fundacao Tecnica

Objetivo: criar a base backend, frontend, banco local, Flyway, Docker Compose, health check e tratamento global de erros.

## Sprint 2 — Autenticacao, Usuario e Workspace

Objetivo: permitir cadastro, login, logout local, criacao automatica de workspace e base segura para isolamento futuro por workspace.

## Sprint 3 — Clientes e Casos

Objetivo: permitir cadastro de clientes e criacao de casos vinculados ao workspace autenticado.

## Sprint 4 — Eventos e Timeline

Objetivo: permitir registro de eventos de evidencia em ordem cronologica dentro de um caso.

## Sprint 5 — Anexos

Objetivo: permitir upload, armazenamento e consulta de anexos vinculados a eventos.

## Sprint 6 — Dossie PDF

Objetivo: permitir gerar dossies operacionais em PDF a partir do historico do caso.

## Sprint 7 — Aceite Publico

Objetivo: permitir criar link publico seguro para aceite simples de entregas, mudancas ou combinados.

## Sprint 8 — Dashboard, Planos e Limites

Objetivo: entregar visao inicial de operacao, casos recentes, pendencias e limites de uso por plano.

## Sprint 9 — Trust, Legal, Seguranca Operacional e LGPD

Objetivo: preparar o EvidNex para uso real com dados de clientes, reduzindo risco juridico, de privacidade, seguranca e expectativa indevida antes da abertura beta.

Escopo:

- Termos de Uso.
- Politica de Privacidade.
- Politica de Cookies, se houver cookies/analytics.
- Politica de Retencao e Exclusao de Dados.
- Politica de Upload e Armazenamento de Arquivos.
- Aviso de Dossie Operacional.
- Aviso de Aceite Simples.
- Checklist LGPD para beta.
- Texto de consentimento para upload de evidencias.
- Texto de responsabilidade do usuario sobre dados de terceiros enviados ao sistema.
- Revisao de HTTPS, CORS, JWT secret, logs, backup, rate limiting e headers basicos de seguranca.
- Preparacao futura para consentimento explicito em Nex AI, Gmail e WhatsApp Business Platform.

Fora do escopo da Sprint 9:

- Implementar Nex AI.
- Implementar Gmail.
- Implementar WhatsApp.
- Criar parecer juridico definitivo sem revisao especializada.
- Prometer validade juridica garantida.
- Prometer compliance enterprise completo.

Criterios de aceite da Sprint 9:

- Termos de Uso rascunhados.
- Politica de Privacidade rascunhada.
- Politica de Retencao rascunhada.
- Avisos de dossie e aceite definidos.
- Checklist LGPD criado.
- Nenhum texto promete validade juridica garantida.
- Nenhum texto diz que substitui advogado, contrato ou assinatura digital avancada.
- Producao futura exige HTTPS e secrets fora do repositorio.
- Riscos residuais documentados.

## Sprint 10 — Landing, Beta e Onboarding Comercial

Objetivo: preparar entrada beta, comunicacao comercial, primeira experiencia do usuario e onboarding inicial.

## Sprint 11 — Hardening do MVP Vendavel

Objetivo: revisar seguranca, desempenho, qualidade, UX, documentacao e criterios finais para operacao do MVP.

## Pos-MVP

Objetivo: evoluir capacidades depois da validacao do MVP, preservando simplicidade operacional e seguranca.

## Nex AI Pos-MVP

Objetivo: adicionar IA assistiva apenas depois do MVP manual validado, com sugestoes revisaveis, consentimento explicito e sem registro automatico de eventos oficiais.
