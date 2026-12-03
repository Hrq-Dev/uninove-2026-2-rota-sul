# Arquitetura colaborativa da Rota Sul

## Modelo escolhido

Híbrida.

## Justificativa

Pedidos, remessas e rastreamento ficam centralizados no servidor de
aplicação, enquanto cada parceiro mantém o próprio sistema, fora da Rota Sul.

- **Tolerância a falhas:** como a integração com o parceiro é assíncrona, a
  queda do sistema dele não deve impedir o registro de novos pedidos.
- **Concorrência:** lojista, expedidor, motorista e atendente usam o sistema
  ao mesmo tempo, e o servidor central controla as alterações nos mesmos dados.

A escolha favorece a consistência dos dados e a independência em relação aos
parceiros. Ela sacrifica a simplicidade, por causa da comunicação assíncrona,
e a autonomia dos usuários, pois a queda do servidor central para o sistema.

## Diagramas

- [Componentes](arquitetura/componentes.md)
- [Implantação](arquitetura/implantacao.md)
