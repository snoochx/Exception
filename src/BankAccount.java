class BankAccount {
    private static final int MIN_BALANCE = 100;

    public static void checkBalance(int balance) throws LowBalanceException {
        if (balance < MIN_BALANCE) {
            throw new LowBalanceException("Недостаточно средств: " + balance);
        }
    }
}
