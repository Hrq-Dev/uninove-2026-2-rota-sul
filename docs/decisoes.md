# Decisões técnicas da Rota Sul

Este arquivo registra as escolhas de framework e de padrão de projeto do
sistema, com a justificativa de cada uma. É atualizado ao longo do
semestre.

| Problema | Escolha | Tipo | Justificativa |
|---|---|---|---|
| Estruturar a aplicação e gerenciar o ciclo de vida dos objetos | Spring Boot | framework | Cria e conecta os objetos e configura o servidor sozinho, poupando-nos de escrever e manter esse código repetitivo. |
| Expor operações para outros sistemas por HTTP | Spring Web MVC | framework | Direciona as requisições e converte JSON em objetos Java, trabalho que à mão seria repetido em cada operação. |
| Gravar e ler dados relacionais sem escrever SQL na mão | Spring Data JPA | framework | Gera as consultas comuns e transforma linhas em objetos, eliminando o código manual de conexão e leitura de resultados. |
| Gerar as telas do portal no servidor | Thymeleaf | framework | Mantém o HTML separado do Java, evitando montar páginas juntando pedaços de texto no código. |
| Escrever testes automatizados | JUnit 5 | framework | Encontra, executa e relata os testes de forma padronizada, sem precisarmos criar nossa própria ferramenta de teste. |
| Evitar remessa duplicada para o mesmo pedido | Verificar se o pedido já tem remessa antes de criar outra, com restrição de unicidade no banco (idempotência) | padrão de projeto | Cliques repetidos e reenvios acontecem, e uma duplicata despacharia a mesma compra duas vezes. |
| Paginar em memória a consulta de ocorrências que o atendente faz ao telefone | Percorrer a lista carregada com um objeto que guarda a posição e entrega um bloco por vez (Iterator) | padrão de projeto | O atendente vê poucos registros de cada vez e avança rápido, sem refazer a consulta. |
| Variar o cálculo de frete conforme o parceiro, sem espalhar condicionais | Uma interface de cálculo com uma implementação para cada parceiro (Strategy) | padrão de projeto | Mudar um parceiro afeta só a classe dele, com pouco risco de quebrar os demais. |
| Padronizar a criação de uma Remessa a partir de um Pedido | Um único método que recebe o Pedido, valida e devolve a Remessa preenchida
| Organizar a colaboração entre os atores e os parceiros | Arquitetura híbrida: servidor central e integração assíncrona com parceiros | padrão de projeto | Mantém os dados consistentes no centro sem que a falha de um parceiro impeça o registro de pedidos. |
(Factory Method estático) | padrão de projeto | As regras ficam em um só lugar, evitando remessas incompletas criadas de formas diferentes. |
| Organizar o código em pacotes | br.uni9.rotasul.contexto.camada | padrão de projeto | Separa pedido, expedição e rastreamento, e a dependência de web para service e de service para repository impede que o acesso a dados dependa das telas. |
| Trocar a regra de registro de pedido sem alterar o controlador | Interface PedidoService com duas implementações escolhidas por perfil do Spring | padrão de projeto | O controlador depende só da Descrição de Serviço, e cada Provedor pode ser trocado por configuração sem mudar quem o consome. |
| Empacotar e executar a aplicação | Spring Boot com JAR executável, sem WAR | framework | O Tomcat vai dentro do arquivo, então basta Java 21 para executar, sem administrar um servidor de aplicações à parte. |
| Entregar a mesma remessa em JSON e em XML | Spring Web MVC com negociação de conteúdo pelo cabeçalho Accept | framework | Um recurso mantém uma única URI, e o framework escolhe o formato sem duplicar o endpoint. |
| Integrar com o parceiro legado sem ter um parceiro real | Spring Web Services, com parceiro SOAP simulado no próprio fork a partir do XSD | framework | Gera o WSDL e trata o envelope SOAP, e o mesmo cliente serviria a um parceiro real mudando apenas o endereço. |
| Calcular o frete conforme a região do pedido | Strategy, com uma classe para cada forma de cálculo | padrão de projeto | A fórmula varia em tempo de execução entre frota própria e parceiro, e cada uma pode mudar sem mexer na outra. |
| Criar ocorrências de tipos diferentes | Factory Method, com um criador para cada tipo de ocorrência | padrão de projeto | A validação comum fica em um só lugar, e quem atende a ligação não precisa conhecer as subclasses de Ocorrencia. |

## Nota de rastreabilidade

Registro de 03/12/2026. As quatro linhas de padrão de projeto ainda são
hipóteses e serão revisadas na Aula 11. As linhas de persistência e de
telas serão revisitadas quando a disciplina chegar a esses capítulos.
## Aula 06 - saida do GET /pedidos

[{"id":1,"cliente":"Lojista Ana","descricao":"Duas caixas de pecas automotivas","situacao":"RECEBIDO"},{"id":2,"cliente":"Lojista Ana","descricao":"Duas caixas de pecas automotivas","situacao":"RECEBIDO"}]

## Aula 07: troca de perfil

POST de LOJISTA-BLOQUEADO no perfil risco: HTTP 500. No perfil padrao: HTTP 201.

Notificação de ocorrência: configuração explícita por NotificacaoConfig em vez de @Profile direto em NotificadorDeOcorrenciaConsole e NotificadorDeOcorrenciaWebhookSimulado, para concentrar a decisão de ambiente num único lugar, legível sem abrir cada implementação.

Camada de apresentacao: layout e fragments do Thymeleaf em vez de repetir cabecalho e rodape em cada pagina.

Validacao de PedidoForm e responsabilidade da view; nao substitui a regra de PedidoServicePadrao, que continua recusando pedido sem cliente em qualquer porta de entrada.
