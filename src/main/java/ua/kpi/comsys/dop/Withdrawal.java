package ua.kpi.comsys.dop;

import java.math.BigDecimal;

public record Withdrawal(String accountId, BigDecimal amount, String category) implements Transaction {
    public Withdrawal {
        TransactionInput.requireText(accountId, "accountId");
        TransactionInput.requirePositive(amount);
        TransactionInput.requireText(category, "category");
    }
}
