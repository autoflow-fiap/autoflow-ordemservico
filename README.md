# AutoFlow OS Service

Microsservico dono das ordens de serviço, status oficial, historico e snapshots de cliente/veiculo.

## Ownership

- Nao possui entidades ou FKs de usuario, cliente, veiculo, orcamento ou estoque em database propria.
- Recebe `AbrirOS` e `AtualizarStatusOS` pela fila `autoflow-os-commands`.
- Publica `OSAberta`, `StatusOSAtualizado` e `OSFinalizada` na fila de eventos do orquestrador.
- Valida transicoes locais e deduplica comandos pelo `eventId` da mensagem.

## Local

Use PostgreSQL separado em `autoflow_ordem_servico` e a porta 8082 no Docker Compose.
