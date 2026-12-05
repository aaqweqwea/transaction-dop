package ua.kpi.comsys.dop;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TransactionProcessorTest {
    private final TransactionProcessor processor = new TransactionProcessor();

    @Test
    void formatsDepositExactlyAndPreservesDecimalPlaces() {
        var deposit = new Deposit("ACC-014", new BigDecimal("32.50"));
        assertEquals("Transaction Type: DEPOSIT\nAccount: ACC-014\nAmount: USD 32.50",
                processor.process(deposit));
    }

    @Test
    void formatsWithdrawalWithCategoryBeforeAmount() {
        var withdrawal = new Withdrawal("ACC-014", new BigDecimal("8.25"), "Books");
        assertEquals("Transaction Type: WITHDRAWAL\nAccount: ACC-014\nCategory: Books\nAmount: USD 8.25",
                processor.process(withdrawal));
    }

    @Test
    void formatsTransferWithDistinctEndpoints() {
        var transfer = new Transfer("ACC-014", "ACC-021", new BigDecimal("0.01"));
        assertEquals("Transaction Type: TRANSFER\nFrom: ACC-014\nTo: ACC-021\nAmount: USD 0.01",
                processor.process(transfer));
    }

    @Test
    void rejectsNullTransaction() {
        assertEquals("Transaction cannot be null",
                assertThrows(IllegalArgumentException.class, () -> processor.process(null)).getMessage());
    }
}
