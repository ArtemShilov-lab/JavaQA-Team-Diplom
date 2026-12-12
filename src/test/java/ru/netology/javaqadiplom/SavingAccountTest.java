package ru.netology.javaqadiplom;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SavingAccountTest {
    //тесты на создание сберегательного счёта с корректными параметрами
    @Test
    public void shouldCreateAccountWhenInitialBalanceEqualsMinBalance() {
        SavingAccount atMin = new SavingAccount(
                500,
                500,
                10_000,
                10);
        Assertions.assertEquals(500, atMin.getBalance());
    }

    @Test
    public void shouldCreateAccountWhenInitialBalanceEqualsMaxBalance() {
        SavingAccount atMax = new SavingAccount(
                10_000,
                500,
                10_000,
                10);
        Assertions.assertEquals(10_000, atMax.getBalance());
    }

    @Test
    public void shouldCreateAccountWithValidParameters() {
        SavingAccount account = new SavingAccount(
                5555,
                500,
                10_000,
                30);

        Assertions.assertEquals(5555, account.getBalance());
        Assertions.assertEquals(500, account.getMinBalance());
        Assertions.assertEquals(10_000, account.getMaxBalance());
        Assertions.assertEquals(30, account.getRate());
    }

    @Test
    public void shouldCreateAccountWhenRateIsZero() {
        SavingAccount account = new SavingAccount(
                5555,
                500,
                10_000,
                0);

        Assertions.assertEquals(5555, account.getBalance());
        Assertions.assertEquals(500, account.getMinBalance());
        Assertions.assertEquals(10_000, account.getMaxBalance());
        Assertions.assertEquals(0, account.getRate());
    }

    @Test
    public void shouldCreateAccountWhenMinAndInitialBalanceAreZero() {
        SavingAccount account = new SavingAccount(
                0,
                0,
                10_000,
                13);

        Assertions.assertEquals(0, account.getBalance());
        Assertions.assertEquals(0, account.getMinBalance());
    }

    //тесты на создание сберегательного счёта с некорректными параметрами
    @Test
    public void shouldThrowExceptionWhenRateIsNegative() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new SavingAccount(2_000, 500, 10_000, -1);
        });
    }

    @Test
    public void shouldThrowExceptionWhenMinBalanceIsNegative() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new SavingAccount(0, -5_000, 1_000, 10);
        });
    }

    @Test
    public void shouldThrowExceptionWhenMaxBalanceIsLessThanMinBalance() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new SavingAccount(500, 2_000, 1_000, 10);
        });
    }

    @Test
    public void shouldThrowExceptionWhenInitialBalanceIsLessThanMinBalance() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new SavingAccount(400, 500, 10_000, 10);
        });
    }

    @Test
    public void shouldThrowExceptionWhenInitialBalanceIsMoreThanMaxBalance() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new SavingAccount(10_500, 500, 10_000, 10);
        });
    }

    @Test
    public void shouldThrowExceptionWhenMaxBalanceIsNegative() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new SavingAccount(0, 0, -100, 10);
        });
    }

    //тесты на метод add - корректные параметры
    @Test
    public void shouldAddAmountLessThanMaxBalance() {
        SavingAccount account = new SavingAccount(
                2_000,
                1_000,
                10_000,
                5
        );
        boolean actual = account.add(3_000);
        Assertions.assertTrue(actual);
        Assertions.assertEquals(5_000, account.getBalance());
    }

    @Test
    public void shouldAddAmountUpToMaxBalance() {
        SavingAccount account = new SavingAccount(
                2_000,
                1_000,
                10_000,
                5
        );
        boolean actual = account.add(8_000);
        Assertions.assertTrue(actual);
        Assertions.assertEquals(10_000, account.getBalance());
    }

    @Test
    public void shouldAddAmountWhenMinAndInitialBalancesAreZero() {
        SavingAccount account = new SavingAccount(
                0,
                0,
                10_000,
                5
        );
        boolean actual = account.add(8_000);
        Assertions.assertTrue(actual);
        Assertions.assertEquals(8_000, account.getBalance());
    }

    //тесты на метод add - некорректные параметры
    @Test
    public void shouldNotAddAmountWhenBalanceEqualsMax() {
        SavingAccount account = new SavingAccount(
                10_000,
                1_000,
                10_000,
                5
        );
        boolean actual = account.add(1_000);
        Assertions.assertFalse(actual);
        Assertions.assertEquals(10_000, account.getBalance());
    }

    @Test
    public void shouldNotAddAmountMoreThanMaxBalance() {
        SavingAccount account = new SavingAccount(
                9_000,
                1_000,
                10_000,
                5
        );
        boolean actual = account.add(2_000);
        Assertions.assertFalse(actual);
        Assertions.assertEquals(9_000, account.getBalance());
    }

    @Test
    public void shouldNotAddWhenAmountIsNegative() {
        SavingAccount account = new SavingAccount(
                6_000,
                1_000,
                10_000,
                5
        );
        boolean actual = account.add(-2_000);
        Assertions.assertFalse(actual);
        Assertions.assertEquals(6_000, account.getBalance());
    }

    @Test
    public void shouldNotAddWhenAmountIsZero() {
        SavingAccount account = new SavingAccount(
                6_000,
                1_000,
                10_000,
                5
        );
        boolean actual = account.add(0);
        Assertions.assertFalse(actual);
        Assertions.assertEquals(6_000, account.getBalance());
    }

    //тесты для метода pay - корректные параметры
    @Test
    public void shouldWithdrawAmountMoreThanMinBalance() {
        SavingAccount account = new SavingAccount(
                5_000,
                1_000,
                10_000,
                5
        );
        boolean actual = account.pay(3_000);
        Assertions.assertTrue(actual);
        Assertions.assertEquals(2_000, account.getBalance());
    }

    @Test
    public void shouldWithdrawAmountUpToMinBalance() {
        SavingAccount account = new SavingAccount(
                5_000,
                1_000,
                10_000,
                5
        );
        boolean actual = account.pay(4_000);
        Assertions.assertTrue(actual);
        Assertions.assertEquals(1_000, account.getBalance());
    }

    @Test
    public void shouldWithdrawWhenMinBalanceIsZero() {
        SavingAccount account = new SavingAccount(
                5_000,
                0,
                10_000,
                5
        );
        boolean actual = account.pay(4_000);
        Assertions.assertTrue(actual);
        Assertions.assertEquals(1_000, account.getBalance());
    }

    //тесты для метода pay - некорректные параметры
    @Test
    public void shouldNotWithdrawWhenBalanceBecomesLessThanMinBalance() {
        SavingAccount account = new SavingAccount(
                5_000,
                1_000,
                10_000,
                5
        );
        boolean actual = account.pay(5_000);
        Assertions.assertFalse(actual);
        Assertions.assertEquals(5_000, account.getBalance());
    }

    @Test
    public void shouldNotWithdrawWhenAmountIsNegative() {
        SavingAccount account = new SavingAccount(
                5_000,
                1_000,
                10_000,
                5
        );
        boolean actual = account.pay(-5_000);
        Assertions.assertFalse(actual);
        Assertions.assertEquals(5_000, account.getBalance());
    }

    @Test
    public void shouldNotWithdrawWhenBalanceIsAlreadyAtMinBalance() {
        SavingAccount account = new SavingAccount(
                1_000,
                1_000,
                10_000,
                5
        );
        boolean actual = account.pay(500);
        Assertions.assertFalse(actual);
        Assertions.assertEquals(1_000, account.getBalance());
    }

    @Test
    public void shouldNotWithdrawWhenAmountIsZero() {
        SavingAccount account = new SavingAccount(
                8_000,
                1_000,
                10_000,
                5
        );
        boolean actual = account.pay(0);
        Assertions.assertFalse(actual);
        Assertions.assertEquals(8_000, account.getBalance());
    }

    //тесты на метод yearChange
    @Test
    public void shouldCalculateInterestForSavings() {
        SavingAccount account = new SavingAccount(
                200,
                100,
                10_000,
                15
        );
        int actual = account.yearChange();
        Assertions.assertEquals(30, actual);
    }

    @Test
    public void shouldCalculateInterestForSavingsWhenBalanceIsZero() {
        SavingAccount account = new SavingAccount(
                0,
                0,
                10_000,
                15
        );
        int actual = account.yearChange();
        Assertions.assertEquals(0, actual);
    }

    @Test
    public void shouldCalculateInterestAndRound() {
        SavingAccount account = new SavingAccount(
                99,
                0,
                10_000,
                15
        );
        int actual = account.yearChange();
        Assertions.assertEquals(14, actual);
    }

    @Test
    public void shouldCalculateInterestWhenRateIsZero() {
        SavingAccount account = new SavingAccount(
                300,
                0,
                10_000,
                0
        );
        int actual = account.yearChange();
        Assertions.assertEquals(0, actual);
    }

    @Test
    public void shouldCalculateInterestWhenBalanceLessThanHundred() {
        SavingAccount account = new SavingAccount(
                40,
                0,
                10_000,
                15
        );
        int actual = account.yearChange();
        Assertions.assertEquals(6, actual);
    }

    @Test
    public void shouldCalculateInterestOnLargeBalance() {
        SavingAccount account = new SavingAccount(
                100_000_000,
                0,
                Integer.MAX_VALUE,
                50
        );

        int actual = account.yearChange();

        Assertions.assertEquals(50_000_000, actual);
    }
}