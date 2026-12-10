
package ru.netology.javaqadiplom;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CreditAccountTest {

    // Вспомогательный метод для подготовки отрицательного баланса
    private CreditAccount accountWithBalance(
            int balance, int creditLimit, int rate) {

        CreditAccount account =
                new CreditAccount(0, creditLimit, rate);

        account.balance = balance;
        return account;
    }

    // Проверка конструктора

    @Test
    public void shouldCreateAccountWithValidParameters() {
        CreditAccount account = new CreditAccount(1000, 5000, 15);

        Assertions.assertEquals(1000, account.getBalance());
        Assertions.assertEquals(5000, account.getCreditLimit());
        Assertions.assertEquals(15, account.getRate());
    }

    @Test
    public void shouldThrowExceptionForNegativeInitialBalance() {
        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> new CreditAccount(-100, 5000, 15)
        );
    }

    @Test
    public void shouldThrowExceptionForNegativeCreditLimit() {
        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> new CreditAccount(1000, -500, 15)
        );
    }

    @Test
    public void shouldAcceptZeroRate() {
        CreditAccount account = new CreditAccount(1000, 5000, 0);

        Assertions.assertEquals(0, account.getRate());
    }

    @Test
    public void shouldThrowExceptionForNegativeRate() {
        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> new CreditAccount(1000, 5000, -15)
        );
    }

    // Проверка pay()

    @Test
    public void shouldSubtractPaymentFromPositiveBalance() {
        CreditAccount account = new CreditAccount(1000, 500, 15);

        Assertions.assertTrue(account.pay(100));
        Assertions.assertEquals(900, account.getBalance());
    }

    @Test
    public void shouldSubtractPaymentFromNegativeBalance() {
        CreditAccount account = accountWithBalance(-100, 500, 15);

        Assertions.assertTrue(account.pay(100));
        Assertions.assertEquals(-200, account.getBalance());
    }

    @Test
    public void shouldAllowPaymentAtExactCreditLimit() {
        CreditAccount account = new CreditAccount(100, 500, 15);

        Assertions.assertTrue(account.pay(600));
        Assertions.assertEquals(-500, account.getBalance());
    }

    @Test
    public void shouldRejectPaymentBeyondCreditLimitWithoutChangingBalance() {
        CreditAccount account = new CreditAccount(100, 500, 15);

        Assertions.assertFalse(account.pay(601));
        Assertions.assertEquals(100, account.getBalance());
    }

    @Test
    public void shouldRejectZeroPayment() {
        CreditAccount account = new CreditAccount(1000, 500, 15);

        Assertions.assertFalse(account.pay(0));
        Assertions.assertEquals(1000, account.getBalance());
    }

    @Test
    public void shouldRejectNegativePayment() {
        CreditAccount account = new CreditAccount(1000, 500, 15);

        Assertions.assertFalse(account.pay(-100));
        Assertions.assertEquals(1000, account.getBalance());
    }

    // Проверка add()

    @Test
    public void shouldAddAmountToPositiveBalance() {
        CreditAccount account = new CreditAccount(1000, 5000, 15);

        Assertions.assertTrue(account.add(500));
        Assertions.assertEquals(1500, account.getBalance());
    }

    @Test
    public void shouldAddAmountToNegativeBalance() {
        CreditAccount account = accountWithBalance(-200, 5000, 15);

        Assertions.assertTrue(account.add(100));
        Assertions.assertEquals(-100, account.getBalance());
    }

    @Test
    public void shouldRejectZeroAddition() {
        CreditAccount account = new CreditAccount(1000, 5000, 15);

        Assertions.assertFalse(account.add(0));
        Assertions.assertEquals(1000, account.getBalance());
    }

    @Test
    public void shouldRejectNegativeAddition() {
        CreditAccount account = new CreditAccount(1000, 5000, 15);

        Assertions.assertFalse(account.add(-100));
        Assertions.assertEquals(1000, account.getBalance());
    }

    // Проверка yearChange()

    @Test
    public void shouldReturnZeroForPositiveBalance() {
        CreditAccount account = new CreditAccount(200, 5000, 15);

        Assertions.assertEquals(0, account.yearChange());
    }

    @Test
    public void shouldCalculateInterestForNegativeBalance() {
        CreditAccount account = accountWithBalance(-50, 5000, 15);

        Assertions.assertEquals(-7, account.yearChange());
    }

    @Test
    public void shouldCalculateInterestForNegativeBalanceMultipleOfHundred() {
        CreditAccount account = accountWithBalance(-200, 5000, 15);

        Assertions.assertEquals(-30, account.yearChange());
    }

    @Test
    public void shouldReturnZeroForZeroBalance() {
        CreditAccount account = new CreditAccount(0, 5000, 15);

        Assertions.assertEquals(0, account.yearChange());
    }
}
