# A Rota Sul como sistema colaborativo

Lojista, expedidor, motorista, atendente e transportadora parceira têm um
trabalho em comum: entregar o volume certo no destino certo com rastreio
íntegro. Cada um cuida de uma parte, e depende das informações e das ações
dos outros para que a entrega aconteça.

| Interação | Dimensão 3C | Síncrona ou assíncrona | Por quê |
|---|---|---|---|
| O lojista envia o pedido ao expedidor | comunicação | assíncrona | É a passagem de uma informação, que o expedidor lê quando puder. |
| O atendente telefona ao motorista para saber de um atraso | comunicação | síncrona | Os dois trocam informação ao mesmo tempo, na ligação. |
| O parceiro informa ao atendente a entrega da última milha | comunicação | assíncrona | É um aviso registrado, sem exigir que o atendente esteja disponível na hora. |
| O expedidor reserva volumes para a rota de um motorista | coordenação | assíncrona | Distribui tarefas e recursos antes da saída, evitando que um volume fique em duas rotas. |
| O motorista avisa ao expedidor a saída do veículo pelo sistema | coordenação | assíncrona | Marca a etapa do trabalho e libera o expedidor para organizar as próximas saídas. |
| O expedidor combina por telefone com o parceiro o horário de repasse dos volumes | coordenação | síncrona | Acerta no mesmo momento quem faz o quê e quando. |
| O expedidor e o motorista conferem juntos os volumes da remessa no carregamento | cooperação | síncrona | Os dois alteram ao mesmo tempo a mesma Remessa, marcando os volumes conferidos. |
| O motorista abre uma ocorrência de avaria que o atendente complementa | cooperação | assíncrona | Os dois alteram a mesma Ocorrencia, em momentos diferentes. |
| O atendente reabre um pedido para o lojista corrigir o endereço | cooperação | assíncrona | Os dois alteram o mesmo Pedido até que ele fique correto. |

## Requisitos não funcionais

### Necessários

- **Segurança de acesso:** o lojista que envia o pedido só pode ver e alterar os próprios pedidos.
- **Controle de transações de acesso:** na conferência da remessa, a alteração de um usuário não pode apagar a do outro.
- **Serviços de log e auditoria:** na ocorrência de avaria, é preciso saber quem registrou ou alterou cada informação e quando.
- **Transparência a falhas:** se o aviso de entrega do parceiro falhar, a informação não pode ser perdida nem duplicada.
- **Pool de recursos:** as consultas de rastreio do atendente reaproveitam conexões com o banco e respondem mais rápido.

### Descartados nesta etapa

- **Gerenciamento de clusters:** o sistema roda em um processo só até a Aula 19, então não há grupo de servidores para gerenciar.
- **Balanceamento de carga:** com uma única instância, não há entre quem dividir as requisições.
- **Reinstalação dinâmica:** nesta fase de estudo, parar a aplicação para publicar uma nova versão não interrompe uma operação real.

## Conclusão

A Rota Sul é as duas coisas: uma aplicação corporativa e um sistema
colaborativo. É corporativa porque apoia o processo de negócio de entregas,
guardando pedidos, remessas, rotas e ocorrências. É colaborativa porque o
objetivo final do software é fazer pessoas com papéis diferentes trabalharem
em conjunto para entregar o volume certo no destino certo com rastreio
íntegro, comunicando-se, coordenando tarefas e alterando artefatos
compartilhados.