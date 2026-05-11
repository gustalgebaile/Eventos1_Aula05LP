import java.time.LocalDateTime;

public class SaldoCreditadoEvent implements DomainEvent {
    private final String contaId;
    private final double valor;
    private final LocalDateTime occurredOn;

    public SaldoCreditadoEvent(String contaId, double valor) {
        this.contaId = contaId;
        this.valor = valor;
        this.occurredOn = LocalDateTime.now();
    }

    @Override
    public LocalDateTime occurredOn() {
        return occurredOn;
    }

    @Override
    public String toString() {
        return "SaldoCreditadoEvent{" +
                "contaId='" + contaId + '\'' +
                ", valor=" + valor +
                ", em=" + occurredOn +
                '}';
    }
}

