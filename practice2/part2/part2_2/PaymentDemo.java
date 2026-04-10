package part2.part2_2;

sealed interface PaymentMethod permits CreditCard, BankTransfer, CryptoWallet {
    String process(double amount);
    double fee(double amount);
}

record CreditCard(String cardNumber, String holder) implements PaymentMethod {
    @Override
    public String process(double amount) {
        String masked = cardNumber.substring(cardNumber.length() - 4);
        return "Оплата картой *" + masked + ": " + (int) amount + " руб.";
    }

    @Override
    public double fee(double amount) {
        return amount * 0.02;
    }
}

record BankTransfer(String bankName, String iban) implements PaymentMethod {
    @Override
    public String process(double amount) {
        return "Перевод через " + bankName + ": " + (int) amount + " руб.";
    }

    @Override
    public double fee(double amount) {
        return 50.0;
    }
}

record CryptoWallet(String address, String currency) implements PaymentMethod {
    @Override
    public String process(double amount) {
        return "Криптоплатёж (" + currency + "): " + (int) amount + " руб.";
    }

    @Override
    public double fee(double amount) {
        return amount * 0.015;
    }
}

class PaymentProcessor {
    public static void describe(PaymentMethod pm) {
        String info = switch (pm) {
            case CreditCard cc ->
                    "  Карта: *" + cc.cardNumber().substring(cc.cardNumber().length() - 4)
                            + ", держатель: " + cc.holder();
            case BankTransfer bt ->
                    "  Банк: " + bt.bankName() + ", IBAN: " + bt.iban();
            case CryptoWallet cw ->
                    "  Кошелёк: " + cw.address() + ", валюта: " + cw.currency();
        };
        System.out.println(info);
    }
}

public class PaymentDemo {
    public static void main(String[] args) {
        PaymentMethod[] payments = {
            new CreditCard("4111222233334444", "Иван Петров"),
            new BankTransfer("Сбербанк", "RU1234567890"),
            new CryptoWallet("0xABC123", "BTC")
        };

        double amount = 10000;
        for (PaymentMethod pm : payments) {
            System.out.println(pm.process(amount));
            System.out.printf("  Комиссия: %.2f руб.%n", pm.fee(amount));
            PaymentProcessor.describe(pm);
            System.out.println();
        }
    }
}
