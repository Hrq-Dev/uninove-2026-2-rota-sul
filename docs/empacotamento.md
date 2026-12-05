# Empacotamento: JAR executável contra WAR em servidor de aplicações

| Aspecto | Modelo do capítulo, Java EE + servidor de aplicações | Modelo do laboratório, Spring Boot com JAR executável |
|---|---|---|
| Instalação | Instala e administra JBoss ou WebSphere à parte | Só precisa da JVM, e `java -jar` sobe tudo |
| Empacotamento | WAR, com a aplicação, sem o servidor | JAR, com a aplicação e o Tomcat embarcado |
| Portabilidade | Depende do servidor de aplicações do destino | Roda em máquina com Java 21 |
| Infraestrutura | Servidor oferece JTA, JNDI e EJB | Spring cuida da criação e ligação dos objetos |

## Conclusão

A indústria passou a usar o JAR executável porque manter um servidor de
aplicações em cada ambiente dá trabalho e abre espaço para diferenças de
configuração. Com o servidor dentro do próprio arquivo, o mesmo pacote pode
ser levado para outra máquina e para um contêiner, assunto da Aula 19. O papel
dos EJBs, de ter componentes de negócio gerenciados pela plataforma, aqui é
feito pelos beans do Spring, como o `PedidoServicePadrao`, marcado com
`@Service`, que o Spring cria e entrega ao controlador.