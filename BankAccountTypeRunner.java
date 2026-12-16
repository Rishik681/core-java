class BankAccountTypeRunner {
    public static void main(String[] args) {
        BankAccountType.bankAccountInfo(987654321012L);
        BankAccountType.bankAccountInfo("Rishi", 'S');
        BankAccountType.bankAccountInfo(54250.75, 4.5f, true);
        BankAccountType.bankAccountInfo("Kar00012",  5714, 2, true);
        BankAccountType.bankAccountInfo(10452, "KAR", 1000.00, 'A', false);
    }
}