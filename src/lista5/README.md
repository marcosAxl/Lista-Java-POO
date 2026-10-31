RESPOSTAS:

Questão 1

Métodos com corpo em interfaces (default e static) passaram a ser possíveis a partir do Java 8.

default: serve para evoluir uma interface sem quebrar as classes que já a implementam.
Foi assim que o Java 8 acrescentou stream() e forEach() às coleções sem exigir que todas as classes mudassem.
A classe pode usar o comportamento padrão ou sobrescrevê-lo.

static: serve para colocar métodos utilitários dentro da própria interface,
chamados por NomeDaInterface.metodo(), sem precisar de uma classe auxiliar separada (como Comparator.comparing()).
Esses métodos não são herdados pelas classes que implementam a interface.

Questão 2

Uma classe que depende de uma interface, e não de uma implementação concreta,
só conhece o “contrato” (o que pode ser feito)e não “como” é feito. Isso traz três vantagens:

Baixo acoplamento: dá para trocar uma implementação por outra sem alterar quem a usa.
Fácil manutenção e extensão: novas implementações entram no sistema sem mexer no código existente.
Testabilidade: nos testes, uma implementação falsa substitui a real.

Exemplo: um sistema de notificações.

java
interface Notificador { void enviar(String mensagem); }
class EmailNotificador implements Notificador { /* ... */ }
class SmsNotificador implements Notificador { /* ... */ }

class PedidoService {
private final Notificador notificador;
PedidoService(Notificador n) { this.notificador = n; }
void finalizar() { notificador.enviar("Pedido finalizado!"); }
}

Se amanhã for preciso notificar por WhatsApp, basta criar uma nova classe que implemente Notificador.
O PedidoService não muda. Se ele usasse EmailNotificador diretamente, ficaria preso ao e-mail.