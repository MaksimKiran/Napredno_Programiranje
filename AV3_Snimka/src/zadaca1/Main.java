package zadaca1;

import java.util.ArrayList;
import java.util.List;

public class Main {

    class InsufficientFundsException extends Exception{
        public InsufficientFundsException(double currentAmount, double withdrawAmount) {
            super(String.format("Unable to withdraw: your current amount is %.2f, trying to withdraw %.2f", currentAmount, withdrawAmount));
        }
    }

    class Bank {
        private List<Account> accounts;

        public Bank(List<Account> accounts) {
            this.accounts = accounts;
        }

        public double totalAssests() {
            double sum = 0;
            for (Account account : accounts) {
                sum += account.getCurrentAmount();
            }
            return sum;
            //return accounts.stream().mapToDouble(Account::getCurrentAmount).sum();
        }

        public void addInterest() {
            for (Account account : accounts) {
                if (account instanceof InterestBearingAccount iba) {
                    iba.addInterest();
                }
            }
        }
    }


    abstract class Account{

        public static final double INTEREST_RATE = 0.03;
        private String accountOwner;
        private int id;
        private static int idSeed = 10000;
        private double currentAmount;

        public Account(String accountOwner, double currentAmount) {
            this.accountOwner = accountOwner;
            this.id = ++idSeed;
            this.currentAmount = currentAmount;
        }

        public double getCurrentAmount() {
            return currentAmount;
        }

        public void addAmount(double amount) {
            this.currentAmount += amount;
        }

        public void withdrawAmount(double amount) throws InsufficientFundsException {
            if (currentAmount >= amount){
                this.currentAmount -= amount;
            } else throw new InsufficientFundsException(currentAmount, amount);

        }
    }

    class InterestCheckingAccount extends Account implements InterestBearingAccount {
        public InterestCheckingAccount(String accountOwner, double currentAmount) {
            super(accountOwner, currentAmount);
        }

        @Override
        public void addInterest() {
            addAmount(getCurrentAmount() * INTEREST_RATE);
        }
    }

    class PlatinumCheckingAccount extends InterestCheckingAccount {
        public PlatinumCheckingAccount(String accountOwner, double currentAmount) {
            super(accountOwner, currentAmount);
        }

        @Override
        public void addInterest() {
            addAmount(getCurrentAmount() * INTEREST_RATE * 2);
        }
    }

    class NonInterestCheckingAccount extends Account {
        public NonInterestCheckingAccount(String accountOwner, double currentAmount) {
            super(accountOwner, currentAmount);
        }
    }

    interface InterestBearingAccount {
        void addInterest();
    }
}
