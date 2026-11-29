#!/usr/bin/env bash
# Sequência CRUD MecâniQA API.
# Execute no Git Bash/WSL com a API e o MySQL ativos:
#   bash postman/mecaniqa-crud.sh
# Após cada POST, informe o ID recebido no JSON da resposta.
# Os corpos de status são strings JSON, conforme o contrato atual da API.

set -e

BASE_URL="${BASE_URL:-http://localhost:8081}"

printf '\n=== PEÇA: criar ===\n'
curl -i -X POST "$BASE_URL/api/peca/salvarPeca" \
  -H "Content-Type: application/json" \
  -d '{"codigoDeBarras":"7891234567890","fornecedor":"Auto Pecas Central","quantidadeEstoque":20,"tamanho":1.5,"cor":"Preto","categoriaPeca":"MOTOR","precoCusto":125.50,"precoVenda":189.90}'

read -r -p "Informe idPeca da resposta: " PECA_ID
[[ "$PECA_ID" =~ ^[0-9]+$ ]] || { echo "ID da peça inválido."; exit 1; }

printf '\n=== PEÇA: listar e buscar ===\n'
curl -i "$BASE_URL/api/peca/pecas"
curl -i "$BASE_URL/api/peca/$PECA_ID"

printf '\n=== PEÇA: atualizar preços e estoque ===\n'
curl -i -X PUT "$BASE_URL/api/peca/updatePrecoCusto/$PECA_ID" \
  -H "Content-Type: application/json" -d '130.00'
curl -i -X PUT "$BASE_URL/api/peca/updatePrecoVenda/$PECA_ID" \
  -H "Content-Type: application/json" -d '199.90'
curl -i -X PUT "$BASE_URL/api/peca/updateQuantidade/$PECA_ID" \
  -H "Content-Type: application/json" -d '18'

printf '\n=== SERVIÇO: criar ===\n'
curl -i -X POST "$BASE_URL/api/servico/salvarServico" \
  -H "Content-Type: application/json" \
  -d '{"nomeServico":"Troca de oleo","tempoEstimado":60,"custoTabelado":150.00}'

read -r -p "Informe idServico da resposta: " SERVICO_ID
[[ "$SERVICO_ID" =~ ^[0-9]+$ ]] || { echo "ID do serviço inválido."; exit 1; }

printf '\n=== SERVIÇO: listar, buscar e atualizar ===\n'
curl -i "$BASE_URL/api/servico/servicos"
curl -i "$BASE_URL/api/servico/$SERVICO_ID"
curl -i -X PUT "$BASE_URL/api/servico/updateTempoEstimado/$SERVICO_ID" \
  -H "Content-Type: application/json" -d '75'
curl -i -X PUT "$BASE_URL/api/servico/updateCustoTabelado/$SERVICO_ID" \
  -H "Content-Type: application/json" -d '175.00'

printf '\n=== ORDEM DE SERVIÇO: criar ===\n'
curl -i -X POST "$BASE_URL/api/ordemservico/salvarOrdemServico" \
  -H "Content-Type: application/json" -d '{"status":"ABERTO"}'

read -r -p "Informe id da ordem de serviço da resposta: " OS_ID
[[ "$OS_ID" =~ ^[0-9]+$ ]] || { echo "ID da ordem inválido."; exit 1; }

printf '\n=== ORDEM DE SERVIÇO: listar, buscar e atualizar status ===\n'
curl -i "$BASE_URL/api/ordemservico/ordemServicos"
curl -i "$BASE_URL/api/ordemservico/ordemServico/$OS_ID"
curl -i -X PUT "$BASE_URL/api/ordemservico/updateOrdemServico/$OS_ID" \
  -H "Content-Type: application/json" -d '"EM_EXECUCAO"'
curl -i -X PUT "$BASE_URL/api/ordemservico/updateOrdemServico/$OS_ID" \
  -H "Content-Type: application/json" -d '"EXECUTADO"'

printf '\n=== ORDEM: tentativa após EXECUTADO (esperado: HTTP 409) ===\n'
curl -i -X PUT "$BASE_URL/api/ordemservico/updateOrdemServico/$OS_ID" \
  -H "Content-Type: application/json" -d '"PAGO"'

printf '\n=== PEDIDO: criar com um item da peça criada ===\n'
curl -i -X POST "$BASE_URL/api/pedidos/salvarPedido" \
  -H "Content-Type: application/json" \
  -d "{\"status\":\"ORCANDO\",\"itens\":[{\"peca\":{\"idPeca\":$PECA_ID},\"quantidade\":2}]}"

read -r -p "Informe id do pedido da resposta: " PEDIDO_ID
[[ "$PEDIDO_ID" =~ ^[0-9]+$ ]] || { echo "ID do pedido inválido."; exit 1; }

printf '\n=== PEDIDO: listar, buscar, adicionar item e atualizar status ===\n'
curl -i "$BASE_URL/api/pedidos/pedidos"
curl -i "$BASE_URL/api/pedidos/$PEDIDO_ID"
curl -i -X POST "$BASE_URL/api/pedidos/$PEDIDO_ID/item" \
  -H "Content-Type: application/json" \
  -d "{\"peca\":{\"idPeca\":$PECA_ID},\"quantidade\":1}"
curl -i -X PUT "$BASE_URL/api/pedidos/$PEDIDO_ID/status" \
  -H "Content-Type: application/json" -d '"PAGO"'

printf '\n=== ERRO ESPERADO: peça inexistente (HTTP 404) ===\n'
curl -i "$BASE_URL/api/peca/999999999"

printf '\n=== LIMPEZA: apague pedido antes da peça referenciada ===\n'
curl -i -X DELETE "$BASE_URL/api/pedidos/deletarPedido/$PEDIDO_ID"
curl -i -X DELETE "$BASE_URL/api/ordemservico/deleteOrdemServico/$OS_ID"
curl -i -X DELETE "$BASE_URL/api/servico/deletarServico/$SERVICO_ID"
curl -i -X DELETE "$BASE_URL/api/peca/deletarPeca/$PECA_ID"

printf '\nFim da sequência. Esperado: POST 201, GET/PUT 200, DELETE 204; erros marcados 404/409.\n'

