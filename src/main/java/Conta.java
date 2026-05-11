import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Conta {
    private final String id;
    private double saldo;
    private final List<DomainEvent> events = new ArrayList<>();

    public Conta(String id) {
        this.id = id;
        this.saldo = 0;
    }

    public void creditar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor inválido");
        }
        saldo += valor;
        events.add(new SaldoCreditadoEvent(id, valor));
    }

    public void debitar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor inválido");
        }
        if (saldo < valor) {
            throw new IllegalStateException("Saldo insuficiente");
        }
        saldo -= valor;
        events.add(new SaldoDebitadoEvent(id, valor));
    }

    public List<DomainEvent> getEvents() {
        return Collections.unmodifiableList(events);
    }

    public double getSaldo() {
        return saldo;
    }
}