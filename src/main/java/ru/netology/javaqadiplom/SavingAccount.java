package ru.netology.javaqadiplom;

/**
 * Сберегательный счёт.
 * Может иметь баланс только в пределах от указанного минимального
 * до указанного максимального включительно.
 * Не может уходить в минус (минимальный баланс не может быть отрицательным).
 * Имеет ставку — количество процентов годовых на остаток.
 */
public class SavingAccount extends Account {

    protected int minBalance;
    protected int maxBalance;

    /**
     * Создаёт новый объект сберегательного счёта с заданными параметрами.
     * Если параметры некорректны, выбрасывается IllegalArgumentException.
     *
     * @param initialBalance начальный баланс
     * @param minBalance минимальный баланс
     * @param maxBalance максимальный баланс
     * @param rate неотрицательная ставка в процентах годовых
     */
    public SavingAccount(int initialBalance, int minBalance,
                         int maxBalance, int rate) {

        if (maxBalance < 0) {
            throw new IllegalArgumentException(
                    "Максимальный баланс не может быть отрицательным: " + maxBalance
            );
        }

        if (rate < 0) {
            throw new IllegalArgumentException(
                    "Накопительная ставка не может быть отрицательной, а у вас: " + rate
            );
        }

        if (minBalance < 0) {
            throw new IllegalArgumentException(
                    "Минимальный баланс не может быть отрицательным: " + minBalance
            );
        }

        if (maxBalance < minBalance) {
            throw new IllegalArgumentException(
                    "Максимальный баланс (" + maxBalance
                            + ") не может быть меньше минимального ("
                            + minBalance + ")"
            );
        }

        if (initialBalance < minBalance) {
            throw new IllegalArgumentException(
                    "Начальный баланс (" + initialBalance
                            + ") не может быть меньше минимального баланса ("
                            + minBalance + ")"
            );
        }

        if (initialBalance > maxBalance) {
            throw new IllegalArgumentException(
                    "Начальный баланс (" + initialBalance
                            + ") не может превышать максимальный баланс ("
                            + maxBalance + ")"
            );
        }

        this.balance = initialBalance;
        this.minBalance = minBalance;
        this.maxBalance = maxBalance;
        this.rate = rate;
    }

    /**
     * Операция оплаты с карты на указанную сумму.
     * Баланс уменьшается только при успешной операции.
     *
     * @param amount сумма покупки
     * @return true, если операция прошла успешно, false иначе
     */
    @Override
    public boolean pay(int amount) {
        if (amount <= 0) {
            return false;
        }

        int newBalance = balance - amount;

        if (newBalance < minBalance) {
            return false;
        }

        balance = newBalance;
        return true;
    }

    /**
     * Операция пополнения карты на указанную сумму.
     *
     * @param amount сумма пополнения
     * @return true, если операция прошла успешно, false иначе
     */
    @Override
    public boolean add(int amount) {
        if (amount <= 0) {
            return false;
        }

        if (balance + amount <= maxBalance) {
            balance += amount;
            return true;
        } else {
            return false;
        }
    }

    /**
     * Расчёт процентов на остаток счёта за год.
     * Дробная часть отбрасывается.
     *
     * @return сумма начисленных процентов
     */
    @Override
    public int yearChange() {
        return (int) ((long) balance * rate / 100);
    }

    public int getMinBalance() {
        return minBalance;
    }

    public int getMaxBalance() {
        return maxBalance;
    }
}