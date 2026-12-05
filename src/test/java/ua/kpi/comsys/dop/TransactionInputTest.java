package ua.kpi.comsys.dop;

import java.math.BigDecimal;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertThrows;

class TransactionInputTest {
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"  ", "\t", "\n"})
    void rejectsMissingTextInEveryRecordComponent(String text) {
        assertThrows(IllegalArgumentException.class, () -> new Deposit(text, BigDecimal.ONE));
        assertThrows(IllegalArgumentException.class, () -> new Withdrawal(text, BigDecimal.ONE, "Travel"));
        assertThrows(IllegalArgumentException.class, () -> new Withdrawal("ACC-01", BigDecimal.ONE, text));
        assertThrows(IllegalArgumentException.class, () -> new Transfer(text, "ACC-02", BigDecimal.ONE));
        assertThrows(IllegalArgumentException.class, () -> new Transfer("ACC-01", text, BigDecimal.ONE));
    }

    @ParameterizedTest
    @MethodSource("invalidAmounts")
    void rejectsMissingOrNonPositiveAmounts(BigDecimal amount) {
        assertThrows(IllegalArgumentException.class, () -> new Deposit("ACC-01", amount));
        assertThrows(IllegalArgumentException.class, () -> new Withdrawal("ACC-01", amount, "Travel"));
        assertThrows(IllegalArgumentException.class, () -> new Transfer("ACC-01", "ACC-02", amount));
    }

    private static Stream<BigDecimal> invalidAmounts() {
        return Stream.of(null, new BigDecimal("0.00"), new BigDecimal("-0.01"));
    }
}
