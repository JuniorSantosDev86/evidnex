# QACHECKPOINTS.md — EvidNex

**Produto:** EvidNex  
**Finalidade:** manter a qualidade sprint a sprint, com checkpoints claros para QA, Codex e desenvolvimento.  
**Base:** Roadmap Three Amigos — PO, Tech Lead e QA Lead.  
**Stack-alvo:** Java 21, Spring Boot, Angular, PostgreSQL, Docker e Nginx.

---

## 1. Objetivo deste documento

Este documento define os checkpoints de qualidade do EvidNex por sprint/bloco.

Ele deve ser usado antes, durante e depois de cada implementação para garantir que o produto continue fiel ao escopo: registrar, organizar, provar e compartilhar evidências operacionais.

Nenhum bloco deve ser considerado pronto sem passar pelos checkpoints aplicáveis.

---

## 2. Estratégia geral de QA

A qualidade do EvidNex deve ser validada em quatro camadas:

1. Testes de unidade: regras de negócio, validações, serviços e utilitários.
2. Testes de integração: endpoints, banco, autenticação, upload, PDF e aceite público.
3. Testes end-to-end críticos: primeiro dossiê, mudança de escopo, aceite público e geração de PDF.
4. Testes exploratórios: UX, mensagens, estados vazios, responsividade, arquivos reais e comportamento com dados incompletos.

---

## 3. Regressão crítica obrigatória em toda sprint

A partir do momento em que cada fluxo existir, ele deve entrar na regressão obrigatória de todas as releases seguintes.

Checklist de regressão:

- Login.
- Criação de workspace automático.
- Criação de cliente.
- Criação de caso.
- Criação de evento.
- Upload de anexo.
- Download ou visualização de anexo.
- Geração de PDF.
- Criação de aceite.
- Resposta pública do cliente.
- Resposta registrada na timeline.
- Evento interno oculto por padrão.
- Limites de plano.
- Isolamento entre workspaces.

---

## 4. Massa de teste mínima

Manter pelo menos os seguintes dados em ambiente local/teste:

### Workspace A

- Usuário A.
- Cliente A.
- Caso A aberto.
- Caso A em disputa.
- Evento compartilhável.
- Evento interno.
- Anexo PNG.
- Anexo PDF.
- Aceite pendente.
- Aceite aprovado.

### Workspace B

- Usuário B.
- Cliente B.
- Caso B.
- Evento B.
- Anexo B.

Uso obrigatório:

- Todo endpoint privado deve ser testado tentando acessar dados do Workspace B com usuário do Workspace A.
- Todo PDF deve ser testado com evento interno e compartilhável.
- Todo aceite público deve ser testado sem autenticação.

---

## 5. Gates globais de qualidade

Um bloco só passa em QA quando:

- Todos os critérios de aceite do bloco foram atendidos.
- Build backend passa.
- Build frontend passa.
- Testes relevantes passam.
- Nenhum bug crítico permanece aberto.
- Nenhum dado vaza entre workspaces.
- Mensagens de erro estão em PT-BR.
- Usuário não vê stack trace.
- Logs não expõem senha, token ou conteúdo sensível desnecessário.
- Fluxos principais anteriores continuam funcionando.

---

## 6. Sprint 0 — Preparação, protótipo e backlog

Objetivo: preparar backlog, arquitetura v0, protótipo e matriz de testes antes do desenvolvimento pesado.

### Checkpoints de produto

- Existe uma frase clara explicando o produto.
- Backlog possui épicos, histórias e critérios de aceite.
- O fluxo principal está definido: cliente -> caso -> evento -> anexo -> dossiê -> aceite.
- Anti-escopo do MVP está documentado.
- Linguagem operacional e não jurídica está definida.

### Checkpoints técnicos

- Stack confirmada: Java 21, Spring Boot, Angular e PostgreSQL.
- Decisão de monólito modular documentada.
- Diagrama inicial de entidades existe.
- Mapa de módulos backend existe.
- Mapa de rotas frontend existe.
- Contrato inicial de API existe ou está esboçado.
- Pipeline mínimo de build planejado.

### Checkpoints de QA

- Matriz de testes v0 criada.
- Riscos críticos documentados: workspace, upload, PDF, aceite e evento interno.
- Definition of Ready criada.
- Definition of Done criada.
- Critérios mínimos de regressão definidos.

### Saída da sprint

Sprint 0 só fecha quando o time consegue iniciar desenvolvimento sem dúvida crítica de escopo.

---

## 7. Sprint 1 — Fundação técnica

Objetivo: criar base backend, frontend, banco, migrations, Docker e tratamento global de erro.

### Testes obrigatórios

- Aplicação sobe com Docker Compose.
- Backend conecta ao PostgreSQL.
- Migrations Flyway executam do zero.
- Health check responde corretamente.
- Frontend carrega tela base.
- Frontend consegue chamar backend.
- Erro da API retorna formato padronizado.
- Stack trace não aparece para usuário final.
- Build backend executa sem falha.
- Build frontend executa sem falha.

### Testes exploratórios

- Derrubar banco e validar erro controlado.
- Rodar migrations em banco limpo.
- Rodar aplicação após rebuild completo.
- Validar variáveis de ambiente ausentes ou inválidas.

### Gate de saída

A aplicação deve rodar localmente ponta a ponta e estar pronta para autenticação.

---

## 8. Sprint 2 — Autenticação, usuário e workspace

Objetivo: permitir cadastro, login, logout e criação automática de workspace.

### Testes funcionais

- Cadastro com dados válidos.
- Cadastro com e-mail já existente.
- Cadastro com senha inválida.
- Login válido.
- Login com senha incorreta.
- Login com e-mail inexistente.
- Logout remove acesso.
- Rota privada bloqueia usuário não autenticado.
- `GET /me` retorna usuário autenticado.
- Cadastro cria workspace automaticamente.
- Usuário inicial é associado ao workspace.

### Testes de segurança

- Senha não é salva em texto puro.
- Token/sessão expira conforme configuração.
- Usuário A não acessa workspace B.
- Endpoint privado sem autenticação retorna 401/403.
- Payload inválido não quebra aplicação.

### Gate de saída

Usuário deve criar conta, entrar no app e ficar isolado em seu workspace.

---

## 9. Sprint 3 — Clientes e casos

Objetivo: permitir cadastro de clientes e criação de casos vinculados a clientes.

### Clientes — testes obrigatórios

- Criar cliente com nome válido.
- Bloquear cliente sem nome.
- Editar cliente.
- Listar clientes do workspace.
- Detalhar cliente.
- Impedir acesso a cliente de outro workspace.
- Bloquear ou confirmar exclusão de cliente com caso vinculado.
- Estado vazio orienta criação do primeiro cliente.

### Casos — testes obrigatórios

- Criar caso com cliente válido.
- Bloquear caso sem cliente.
- Bloquear caso sem título.
- Caso nasce com status `Aberto`.
- Listar casos do workspace.
- Filtrar por status.
- Editar caso.
- Arquivar caso.
- Reabrir caso.
- Arquivar não apaga histórico.
- Impedir acesso a caso de outro workspace.
- Timeline vazia sugere primeiro evento.

### Gate de saída

Usuário deve conseguir criar cliente e caso com segurança por workspace.

---

## 10. Sprint 4 — Eventos e timeline

Objetivo: permitir registro de eventos de evidência em ordem cronológica.

### Testes funcionais

- Criar evento válido.
- Bloquear evento sem caso.
- Bloquear evento sem tipo.
- Bloquear evento sem título.
- Permitir evento com descrição.
- Ordenar eventos por data do acontecimento.
- Diferenciar data do acontecimento e data de criação.
- Editar evento.
- Marcar evento como interno.
- Marcar evento como compartilhável.
- Validar todos os tipos permitidos.
- Validar todos os canais permitidos.
- Validar todos os impactos permitidos.

### Testes de segurança e privacidade

- Usuário A não acessa evento do Workspace B.
- Evento interno aparece identificado no app autenticado.
- Evento interno não deve estar disponível em endpoints públicos futuros.

### Testes exploratórios

- Criar eventos fora de ordem e validar ordenação.
- Criar evento com acentos e textos longos.
- Criar evento com canal “Outro”.
- Validar experiência em caso sem eventos.

### Gate de saída

Usuário deve conseguir montar a história textual do caso em timeline compreensível.

---

## 11. Sprint 5 — Anexos

Objetivo: permitir anexar prints, PDFs e TXT aos eventos.

### Testes funcionais

- Upload de PNG válido.
- Upload de JPG/JPEG válido.
- Upload de PDF válido.
- Upload de TXT válido.
- Listar anexos do evento.
- Baixar ou visualizar anexo.
- Remover anexo com confirmação.
- Anexo removido não aparece mais no evento.
- Registrar usuário que enviou.
- Registrar data de envio.

### Testes de segurança

- Bloquear tipo não permitido.
- Bloquear arquivo acima do limite.
- Bloquear upload sem autenticação.
- Impedir download por outro workspace.
- Sanitizar nome de arquivo.
- Bloquear path traversal.
- Não servir arquivo diretamente por pasta pública.

### Testes exploratórios

- Arquivo com nome contendo espaço, acento e símbolo.
- Arquivo vazio.
- Arquivo com extensão falsa.
- Upload interrompido.
- Múltiplos anexos no mesmo evento.

### Gate de saída

Usuário deve conseguir transformar prints e PDFs em evidências ligadas a eventos sem risco de vazamento.

---

## 12. Sprint 6 — Dossiê PDF

Objetivo: entregar o primeiro grande output de valor do EvidNex.

### Testes funcionais

- Gerar PDF de caso com eventos.
- Gerar PDF de caso sem eventos com mensagem adequada.
- Eventos aparecem em ordem cronológica.
- Dados do caso aparecem corretamente.
- Dados do cliente aparecem corretamente.
- Anexos são referenciados no evento correto.
- Histórico de aceites aparece quando existir.
- Data de geração aparece.
- Status do caso aparece.
- PDF baixa corretamente.
- Geração registra log ou histórico de exportação quando implementado.

### Testes de privacidade

- Evento interno fica fora do PDF por padrão.
- Evento interno só entra quando opção explícita for marcada.
- Usuário A não gera PDF de caso do Workspace B.
- Anexo removido não aparece no PDF.

### Testes de linguagem e posicionamento

- PDF contém aviso operacional.
- PDF não promete validade jurídica.
- PDF não usa termos como “prova legal garantida”.
- Layout parece profissional o suficiente para envio ao cliente.

### Testes técnicos

- PDF com acentos.
- PDF com texto longo.
- PDF com múltiplos eventos.
- PDF com anexos de tipos diferentes.
- PDF com volume razoável de eventos.

### Gate de saída

Dossiê deve estar bom o suficiente para ser mostrado a um cliente real.

---

## 13. Sprint 7 — Aceite público

Objetivo: permitir confirmação simples do cliente sem login.

### Testes funcionais autenticados

- Criar pedido de aceite válido.
- Vincular aceite a caso.
- Vincular aceite opcionalmente a evento.
- Gerar link público.
- Copiar link público.
- Listar aceites do caso.
- Cancelar aceite.
- Exibir status do aceite.

### Testes funcionais públicos

- Acessar aceite sem login.
- Token válido carrega página pública.
- Token inválido retorna erro amigável.
- Cliente aprova com nome.
- Cliente recusa com nome.
- Cliente adiciona comentário opcional.
- Bloquear resposta sem nome.
- Bloquear segunda resposta quando regra for resposta única.
- Aceite expirado não permite resposta.
- Aceite cancelado não permite resposta.

### Testes de timeline

- Aprovação gera evento na timeline.
- Recusa gera evento na timeline.
- Comentário do cliente aparece no evento de resposta.
- Data e hora da resposta são registradas.
- Identificação preenchida pelo cliente é registrada.

### Testes de segurança e privacidade

- Token não é sequencial.
- Página pública mostra apenas conteúdo compartilhável.
- Evento interno não aparece na página pública.
- Cliente não acessa dashboard, caso completo ou anexos privados indevidos.
- Resposta pública não exige autenticação.

### Testes de linguagem

- Página pública informa que aceite não é assinatura digital avançada.
- Botões são claros: aprovar e recusar.
- Mensagens de sucesso e erro são compreensíveis.

### Gate de saída

Cliente deve conseguir responder sem login, e a resposta deve virar evidência na linha do tempo.

---

## 14. Sprint 8 — Dashboard, planos e limites

Objetivo: entregar visão inicial de operação e estrutura de monetização.

### Dashboard — testes obrigatórios

- Dashboard vazio orienta usuário novo.
- Exibir casos recentes.
- Exibir aceites pendentes.
- Exibir casos em disputa.
- Exibir últimos eventos.
- Atalho para criar cliente funciona.
- Atalho para criar caso funciona.
- Atalho para adicionar evidência funciona.
- Dados são filtrados por workspace.

### Planos e limites — testes obrigatórios

- Workspace Free cria até limite de clientes.
- Workspace Free bloqueia cliente acima do limite.
- Workspace Free cria até limite de casos ativos.
- Workspace Free bloqueia casos acima do limite.
- Limite de eventos por caso funciona.
- Limite de armazenamento soma anexos.
- Limite de PDFs por mês funciona.
- Limite de aceites por mês funciona.
- Mensagem de limite explica motivo e próximo passo.
- Workspace A não afeta contagem do Workspace B.
- PDF Free inclui marca EvidNex quando regra estiver ativa.

### Gate de saída

Usuário deve entender pendências, casos recentes e limites sem sentir que o sistema quebrou.

---

## 15. Sprint 9 — Landing, beta e onboarding comercial

Objetivo: conectar produto à validação comercial e guiar usuário ao primeiro dossiê.

### Landing — testes obrigatórios

- Headline comunica dor em poucos segundos.
- CTA principal funciona.
- Formulário de beta captura dados.
- Validação de e-mail funciona.
- Erro de envio é tratado.
- Sucesso de envio é claro.
- Textos não prometem validade jurídica.

### Onboarding — testes obrigatórios

- Usuário novo vê checklist inicial.
- Checklist orienta criar cliente.
- Checklist orienta criar caso.
- Checklist orienta adicionar evidência.
- Checklist orienta gerar dossiê.
- Checklist atualiza conforme ações reais.
- Onboarding não bloqueia usuário experiente.

### Gate de saída

Visitante deve entender a promessa e usuário novo deve saber como criar o primeiro dossiê.

---

## 16. Sprint 10 — Hardening do MVP vendável

Objetivo: preparar o produto para primeiros usuários reais e founder plan.

### Regressão completa

Executar regressão completa do fluxo:

1. Criar conta.
2. Login.
3. Workspace automático.
4. Criar cliente.
5. Criar caso.
6. Criar evento compartilhável.
7. Criar evento interno.
8. Anexar PNG.
9. Anexar PDF.
10. Gerar dossiê sem evento interno.
11. Gerar dossiê privado com evento interno.
12. Criar aceite.
13. Acessar link público sem login.
14. Aprovar como cliente.
15. Ver resposta na timeline.
16. Validar dashboard.
17. Validar limites Free.
18. Validar isolamento com outro workspace.

### Segurança e operação

- Backup mínimo configurado ou documentado.
- Logs estruturados suficientes.
- Nenhum log expõe senha ou token.
- Upload testado com arquivos reais.
- PDF testado com caso realista.
- Aceite testado com link compartilhado.
- Erros comuns possuem mensagens claras.
- Responsividade validada em mobile.
- Performance básica dos endpoints principais revisada.

### Gate final do MVP vendável

MVP só pode ser liberado quando:

- Bugs críticos estão zerados.
- Fluxo principal passa de ponta a ponta.
- Eventos internos não vazam.
- Workspace está isolado.
- Upload é seguro.
- PDF é estável.
- Aceite público é seguro e simples.
- Usuário consegue criar primeiro dossiê sem suporte pesado.

---

## 17. Matriz de prioridade por área

| Área | Prioridade | Motivo |
|---|---:|---|
| Workspace | Crítica | Vazamento entre contas destrói confiança |
| Eventos internos | Crítica | Privacidade do dossiê e aceite público |
| Anexos | Crítica | Upload inseguro é risco técnico e operacional |
| PDF | Crítica | Primeiro output de valor do produto |
| Aceite público | Crítica | Segundo output de valor e superfície pública |
| Auth | Alta | Porta de entrada e segurança básica |
| Clientes | Alta | Base do caso |
| Casos | Alta | Centro operacional do produto |
| Planos e limites | Alta | Base da monetização |
| Dashboard | Média | Apoia uso, mas não substitui fluxo principal |
| Landing | Média | Importante para validação comercial |

---

## 18. Critérios para bug crítico

Um bug é crítico se:

- Permite acesso a dados de outro workspace.
- Exibe evento interno em PDF público ou aceite público.
- Permite download de anexo sem autorização.
- Quebra login ou cadastro.
- Quebra criação de caso.
- Quebra criação de evento.
- Quebra geração de PDF.
- Quebra resposta de aceite público.
- Salva senha sem hash.
- Exibe token, senha ou stack trace ao usuário.
- Corrompe ou apaga histórico sem confirmação.

Bug crítico bloqueia release.

---

## 19. Critérios para bug alto

Um bug é alto se:

- Prejudica fluxo principal, mas possui contorno manual seguro.
- Impede upload de tipo permitido.
- Gera PDF com layout muito ruim, mas conteúdo correto.
- Não atualiza dashboard corretamente.
- Bloqueia limite de plano de forma errada.
- Mostra mensagem confusa em erro relevante.
- Dificulta criação do primeiro dossiê.

Bug alto deve ser corrigido antes de release beta, salvo exceção aprovada pela PO e QA.

---

## 20. Checklist final antes de liberar para beta

- Produto explica valor em poucos segundos.
- Usuário cria primeiro dossiê em menos de 10 minutos com orientação mínima.
- Cadastro, login e workspace funcionam.
- Cliente, caso, evento e anexo funcionam.
- PDF parece profissional.
- Aceite público funciona sem login.
- Eventos internos não vazam.
- Upload é seguro.
- Links públicos usam token forte.
- Limites Free são aplicados.
- Dashboard orienta próximos passos.
- Mensagens estão em PT-BR.
- Produto não promete validade jurídica.
- Logs e backup mínimos existem.
- Regressão principal aprovada.

---

## 21. Checkpoints pós-MVP — Nex AI e conectores premium

Estes checkpoints só se aplicam quando o produto iniciar os blocos premium de IA. Eles não liberam a inclusão de IA no MVP inicial.

### 21.1 Nex AI Assistido

Objetivo: permitir que o usuário cole um texto e receba sugestões de evento.

Testes obrigatórios:

- Gerar sugestão de tipo de evento a partir de texto colado.
- Gerar título e descrição sugeridos.
- Sugerir impacto: escopo, prazo, valor, aprovação, entrega, conflito ou pagamento.
- Sugerir canal de origem quando houver contexto.
- Permitir editar sugestão antes de criar evento.
- Permitir descartar sugestão.
- Garantir que sugestão não vira evento sem ação do usuário.
- Garantir que sugestão não aparece em PDF, aceite ou dashboard como evento oficial.
- Exibir aviso de que a IA pode errar e exige revisão.

Gate de saída:

- A IA deve reduzir trabalho de preenchimento sem remover controle humano.

### 21.2 Fila de Sugestões da IA

Objetivo: centralizar evidências sugeridas antes de virarem eventos oficiais.

Testes obrigatórios:

- Listar sugestões pendentes.
- Filtrar por cliente, caso provável, canal e tipo sugerido.
- Aprovar sugestão e criar `EvidenceEvent`.
- Editar sugestão antes de aprovar.
- Ignorar sugestão.
- Excluir sugestão.
- Registrar usuário que aprovou.
- Registrar data de aprovação.
- Preservar vínculo com fonte original.
- Impedir usuário A de acessar sugestão do Workspace B.
- Impedir sugestão rejeitada de aparecer novamente sem nova captura.

Gate de saída:

- Nenhuma sugestão pode afetar dossiê, aceite ou timeline oficial sem aprovação.

### 21.3 Conector Gmail/Google Workspace

Objetivo: criar sugestões a partir de e-mails autorizados.

Testes obrigatórios:

- Conectar conta com OAuth.
- Registrar consentimento da fonte.
- Selecionar label, remetente ou domínio autorizado.
- Bloquear sincronização sem filtro quando a regra exigir filtro.
- Criar sugestão a partir de e-mail autorizado.
- Ignorar e-mail fora do filtro.
- Desconectar conta.
- Revogar token.
- Excluir dados importados.
- Renovar ou lidar com token expirado sem quebrar o app.
- Validar que tokens não aparecem em logs.
- Validar que tokens são criptografados em repouso.
- Validar que e-mail bruto respeita política de retenção.
- Validar isolamento por workspace.

Gate de saída:

- O conector só pode operar com consentimento, filtro e segurança de token.

### 21.4 Conector WhatsApp Business Platform

Objetivo: criar sugestões a partir de mensagens recebidas via API oficial.

Testes obrigatórios:

- Receber webhook válido.
- Rejeitar webhook com assinatura inválida quando aplicável.
- Mapear número autorizado para cliente.
- Criar sugestão a partir de mensagem recebida.
- Impedir criação de evento oficial sem aprovação.
- Ignorar fonte não configurada.
- Registrar canal como WhatsApp Business Platform.
- Não permitir WhatsApp Web, scraping ou app pessoal.
- Tratar duplicidade de webhook.
- Validar política de retenção de mensagem.
- Validar isolamento por workspace.
- Validar logs sem conteúdo sensível desnecessário.

Gate de saída:

- O conector deve ser oficial, auditável e limitado ao que o usuário autorizou.

### 21.5 Autopilot controlado

Objetivo: permitir automações limitadas depois de confiança validada.

Testes obrigatórios:

- Criar regra por workspace.
- Desativar regra.
- Aplicar regra apenas ao cliente/caso/fonte autorizados.
- Registrar evento automático apenas quando a regra permitir.
- Bloquear automação para eventos de alto risco: valor, prazo, disputa e mudança de escopo, salvo aprovação explícita.
- Registrar log de decisão da IA.
- Permitir desfazer ou arquivar evento gerado.
- Notificar usuário sobre evento criado automaticamente.
- Validar limite por plano.
- Validar desligamento global do Autopilot.

Gate de saída:

- Autopilot nunca pode ser caixa-preta. Toda ação precisa ser explicável, auditável e reversível.

---

## 22. Critérios adicionais para bug crítico em IA

Um bug de IA ou conector é crítico se:

- Cria evento oficial sem autorização quando a configuração não permite.
- Acessa e-mail, mensagem ou sugestão de outro workspace.
- Exibe conteúdo privado ou interno em PDF, aceite ou link público.
- Armazena token OAuth ou credencial sem proteção.
- Registra token, senha, conteúdo sensível ou mensagem bruta em log indevido.
- Usa fonte não autorizada pelo usuário.
- Captura caixa inteira sem filtro quando a regra exige escopo mínimo.
- Usa scraping de WhatsApp Web.
- Não permite desconectar fonte ou revogar acesso.
- Perde rastreabilidade da origem de uma sugestão.

Bug crítico bloqueia release.

---

## 23. Checklist final antes de liberar Nex AI beta

- MVP manual está estável.
- Política de privacidade cobre IA e conectores.
- Consentimento explícito implementado.
- Fontes conectadas podem ser desconectadas.
- Tokens são criptografados.
- Dados importados têm política de retenção.
- Sugestões não viram eventos sem aprovação.
- Usuário pode editar ou ignorar sugestões.
- Isolamento por workspace foi testado.
- Eventos internos continuam ocultos por padrão.
- Logs não expõem dados sensíveis.
- Limites por plano foram aplicados.
- Mensagens explicam que IA pode errar.
- Produto não promete validade jurídica.
- Testes de regressão do MVP continuam passando.

---

## 24. Frase de QA final

> A qualidade do EvidNex não é só “não quebrar”. É proteger a confiança do usuário no histórico que ele está construindo.

Para IA, a frase adicional é:

> Uma sugestão errada pode ser corrigida. Uma evidência automática sem controle pode destruir confiança.
