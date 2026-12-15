package org.example.OOPAssignment;

public class PaymentGateway {
    interface Refundable {
        boolean processRefund(double amount);
    }

    static abstract class PaymentMethod {
        protected String transactionId;
        protected double balance;

        public PaymentMethod(String transactionId, double balance) {
            this.transactionId = transactionId;
            this.balance = balance;
        }

        public String getTransactionId() {
            return transactionId;
        }

        public double getBalance() {
            return balance;
        }

        public abstract boolean pay(double amount);
    }

    static class CreditCardPayment extends PaymentMethod implements Refundable {
        private double creditLimit;

        public CreditCardPayment(String transactionId, double balance, double creditLimit) {
            super(transactionId, balance);
            this.creditLimit = creditLimit;
        }

        public double getCreditLimit() {
            return creditLimit;
        }

        @Override
        public boolean pay(double amount) {
            if (amount > 0 && amount <= (balance + creditLimit)) {
                if (amount <= balance) {
                    balance -= amount;
                } else {
                    double shortage = amount - balance;
                    balance = 0.0;
                    creditLimit -= shortage;
                }
                return true;
            }
            return false;
        }

        @Override
        public boolean processRefund(double amount) {
            if (amount > 0) {
                balance += amount;
                return true;
            }
            return false;
        }
    }

    static class EWalletPayment extends PaymentMethod {
        private double cashbackRate;

        public EWalletPayment(String transactionId, double balance, double cashbackRate) {
            super(transactionId, balance);
            this.cashbackRate = cashbackRate;
        }

        @Override
        public boolean pay(double amount) {
            if (amount > 0 && amount <= balance) {
                balance -= amount;
                balance += amount * cashbackRate;
                return true;
            }
            return false;
        }
    }

    public static void main(String[] args) {
        // Credit Card
        CreditCardPayment cc = new CreditCardPayment("TXN-01", 100.0, 500.0);
        System.out.println(cc.pay(200.0));
        System.out.println(cc.getBalance());
        System.out.println(cc.processRefund(50.0));
        System.out.println(cc.getBalance());

        // E-Wallet
        EWalletPayment wallet = new EWalletPayment("TXN-02", 100.0, 0.10);
        System.out.println(wallet.pay(50.0));
        System.out.println(wallet.getBalance());

        // Interface check
        System.out.println(cc instanceof Refundable);
        System.out.println(wallet instanceof Refundable);
    }
}
