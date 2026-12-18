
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
    @Test
    public void shouldCalculateInterestAtMaximumCreditLimit() {
        CreditAccount account = accountWithBalance(-500_000, 500_000, 50);

        Assertions.assertEquals(-250_000, account.yearChange());
    }
    @Test
    public void shouldAllowAdditionBeyondDebt() {
        CreditAccount account = accountWithBalance(-10000, 500000, 15);

        Assertions.assertTrue(account.add(15000));
        Assertions.assertEquals(5000, account.getBalance());
    }
    @Test
    public void shouldAllowNewPaymentAfterFullDebtRepayment() {
        CreditAccount account = new CreditAccount(10000, 50000, 15);

        // Создаём задолженность 5000
        Assertions.assertTrue(account.pay(15000));
        Assertions.assertEquals(-5000, account.getBalance());

        // Полностью погашаем задолженность
        Assertions.assertTrue(account.add(5000));
        Assertions.assertEquals(0, account.getBalance());

        // Повторно используем кредитный лимит
        Assertions.assertTrue(account.pay(1000));
        Assertions.assertEquals(-1000, account.getBalance());
    }
    @Test
    public void shouldRejectPaymentAfterReachingCreditLimit() {
        CreditAccount account = accountWithBalance(-450000, 500000, 15);

        // Используем оставшуюся часть кредитного лимита
        Assertions.assertTrue(account.pay(50000));
        Assertions.assertEquals(-500000, account.getBalance());

        // Пытаемся превысить кредитный лимит
        Assertions.assertFalse(account.pay(1));
        Assertions.assertEquals(-500000, account.getBalance());
    }
    @Test
    public void shouldReturnZeroInterestWhenRateIsZero() {
        CreditAccount account = accountWithBalance(-500000, 500000, 0);

        Assertions.assertEquals(0, account.yearChange());
    }
    @Test
    public void shouldAllowPaymentWithinOwnBalanceWhenCreditLimitIsZero() {
        CreditAccount account = new CreditAccount(500, 0, 15);

        Assertions.assertTrue(account.pay(500));
        Assertions.assertEquals(0, account.getBalance());

        Assertions.assertFalse(account.pay(1));
        Assertions.assertEquals(0, account.getBalance());
    }
    @Test
    public void shouldAllowPaymentFromZeroBalanceWithinCreditLimit() {
        CreditAccount account = new CreditAccount(0, 500, 15);

        Assertions.assertTrue(account.pay(300));
        Assertions.assertEquals(-300, account.getBalance());

        Assertions.assertTrue(account.pay(200));
        Assertions.assertEquals(-500, account.getBalance());

        Assertions.assertFalse(account.pay(1));
        Assertions.assertEquals(-500, account.getBalance());
    }
    @Test
    public void shouldRecalculateInterestAfterAccountTransactions() {
        CreditAccount account = new CreditAccount(1000, 5000, 15);

        // Создаём задолженность 1000 рублей
        Assertions.assertTrue(account.pay(2000));
        Assertions.assertEquals(-1000, account.getBalance());
        Assertions.assertEquals(-150, account.yearChange());

        // Погашаем половину задолженности
        Assertions.assertTrue(account.add(500));
        Assertions.assertEquals(-500, account.getBalance());
        Assertions.assertEquals(-75, account.yearChange());
    }
    @Test
    public void shouldStopCalculatingInterestAfterFullDebtRepayment() {
        CreditAccount account = new CreditAccount(1000, 5000, 15);

        // Создаём задолженность 1000 рублей
        Assertions.assertTrue(account.pay(2000));
        Assertions.assertEquals(-1000, account.getBalance());

        // Полностью погашаем задолженность
        Assertions.assertTrue(account.add(1000));
        Assertions.assertEquals(0, account.getBalance());

        // Проценты после погашения должны быть нулевыми
        Assertions.assertEquals(0, account.yearChange());
    }
    @Test
    public void shouldAllowAdditionToTurnDebtIntoPositiveBalance() {
        CreditAccount account = new CreditAccount(0, 5000, 15);

        // Создаём долг 1000 рублей
        Assertions.assertTrue(account.pay(1000));
        Assertions.assertEquals(-1000, account.getBalance());

        // Вносим 1500 рублей
        Assertions.assertTrue(account.add(1500));

        // После погашения долга остаётся 500 рублей
        Assertions.assertEquals(500, account.getBalance());

        // На положительный баланс проценты не начисляются
        Assertions.assertEquals(0, account.yearChange());
    }
    @Test
    public void shouldRestoreAvailableCreditAfterPartialRepayment() {
        CreditAccount account = new CreditAccount(0, 500, 15);

        // Используем весь кредитный лимит
        Assertions.assertTrue(account.pay(500));
        Assertions.assertEquals(-500, account.getBalance());

        // Погашаем 200 рублей
        Assertions.assertTrue(account.add(200));
        Assertions.assertEquals(-300, account.getBalance());

        // Используем освободившиеся 200 рублей
        Assertions.assertTrue(account.pay(200));
        Assertions.assertEquals(-500, account.getBalance());

        // Повторная оплата сверх лимита должна отклоняться
        Assertions.assertFalse(account.pay(1));
        Assertions.assertEquals(-500, account.getBalance());
    }
    @Test
    public void shouldNotChangeBalanceWhenCalculatingInterest() {
        CreditAccount account = accountWithBalance(-1000, 5000, 15);

        int firstResult = account.yearChange();
        int secondResult = account.yearChange();

        Assertions.assertEquals(-150, firstResult);
        Assertions.assertEquals(-150, secondResult);
        Assertions.assertEquals(-1000, account.getBalance());
    }
    @Test
    public void shouldAddAmountToZeroBalance() {
        CreditAccount account = new CreditAccount(0, 5000, 15);

        Assertions.assertTrue(account.add(100));
        Assertions.assertEquals(100, account.getBalance());
    }
    @Test
    public void shouldReturnZeroInterestAfterDebtBecomesPositiveBalance() {
        CreditAccount account = accountWithBalance(-500, 500, 15);

        Assertions.assertTrue(account.add(600));
        Assertions.assertEquals(100, account.getBalance());
        Assertions.assertEquals(0, account.yearChange());
    }
    @Test
    public void shouldCreateAccountWhenInitialBalanceExceedsCreditLimit() {
        CreditAccount account = new CreditAccount(600, 500, 15);

        Assertions.assertEquals(600, account.getBalance());
        Assertions.assertEquals(500, account.getCreditLimit());
    }
    @Test
    public void shouldRejectPaymentWhenBalanceAndCreditLimitAreZero() {
        CreditAccount account = new CreditAccount(0, 0, 15);

        Assertions.assertFalse(account.pay(1));
        Assertions.assertEquals(0, account.getBalance());
    }
}
