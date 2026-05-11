
public class Main {
    public static void main(String[] args) {
        Conta conta = new Conta("1");

        conta.creditar(100);
        conta.debitar(40);

        System.out.println("\nSaldo atual: " + conta.getSaldo());

        System.out.println("\nEventos gerados:");
        for (DomainEvent event : conta.getEvents()) {
            System.out.println(event);
        }
    }
}

