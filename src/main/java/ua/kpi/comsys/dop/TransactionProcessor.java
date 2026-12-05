package ua.kpi.comsys.dop;

public class TransactionProcessor {
    public String process(Transaction transaction) {
        if (transaction == null) {
            throw new IllegalArgumentException("Transaction cannot be null");
        }

        return switch (transaction) {
            case Deposit(var account, var amount) -> """
                    Transaction Type: DEPOSIT
                    Account: %s
                    Amount: USD %s""".formatted(account, amount);
            case Withdrawal(var account, var amount, var category) -> """
                    Transaction Type: WITHDRAWAL
                    Account: %s
                    Category: %s
                    Amount: USD %s""".formatted(account, category, amount);
            case Transfer(var from, var to, var amount) -> """
                    Transaction Type: TRANSFER
                    From: %s
                    To: %s
                    Amount: USD %s""".formatted(from, to, amount);
        };
    }
}
