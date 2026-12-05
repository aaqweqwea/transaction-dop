package ua.kpi.comsys.dop;

import java.math.BigDecimal;

public record Transfer(String fromAccount, String toAccount, BigDecimal amount) implements Transaction {
    public Transfer {
        TransactionInput.requireText(fromAccount, "fromAccount");
        TransactionInput.requireText(toAccount, "toAccount");
        TransactionInput.requirePositive(amount);
    }
}
