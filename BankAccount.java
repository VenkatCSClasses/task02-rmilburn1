public class BankAccount {
    private String email;
    private double balance;

    public BankAccount(String email, double balance) {
        if (!isEmailValid(email)) {
            throw new IllegalArgumentException("Invalid email");
        }
        if (!isAmountValid(balance)) {
            throw new IllegalArgumentException("Invalid balance");
        }
        this.email = email;
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public String getEmail() {
        return email;
    }

    public void withdraw(double amount) {
        if (!isAmountValid(amount)) {
            throw new IllegalArgumentException("Invalid amount");
        }
        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient funds");
        }
        balance -= amount;
    }

    public void deposit(double amount) {
        if (!isAmountValid(amount)) {
            throw new IllegalArgumentException("Invalid amount");
        }
        balance += amount;
    }

    public void transfer(double amount, BankAccount destination) {
        withdraw(amount);
        destination.deposit(amount);
    }

    public boolean isEmailValid(String email) {
        if (email == null || email.isEmpty()) {
            return false;
        }

        // Check for invalid characters
        String invalidChars = "!#$%^&*()+=~`'\":;?/<>|\\";
        for (char c : invalidChars.toCharArray()) {
            if (email.indexOf(c) != -1) {
                return false;
            }
        }

        // Check for space
        if (email.contains(" ")) {
            return false;
        }

        // Check for exactly one @ symbol
        int atCount = 0;
        int atIndex = -1;
        for (int i = 0; i < email.length(); i++) {
            if (email.charAt(i) == '@') {
                atCount++;
                atIndex = i;
            }
        }
        if (atCount != 1) {
            return false;
        }

        // Check prefix (before @)
        String prefix = email.substring(0, atIndex);
        if (prefix.length() < 1) {
            return false;
        }

        // Check prefix special characters
        if (prefix.charAt(0) == '-' || prefix.charAt(0) == '_' || prefix.charAt(0) == '.') {
            return false;
        }
        if (prefix.charAt(prefix.length() - 1) == '-' || prefix.charAt(prefix.length() - 1) == '_' || prefix.charAt(prefix.length() - 1) == '.') {
            return false;
        }

        // Check for repeated special characters
        if (email.contains("..") || email.contains("__") || email.contains("--")) {
            return false;
        }

        // Check domain and suffix
        String afterAt = email.substring(atIndex + 1);
        int dotIndex = afterAt.lastIndexOf('.');
        if (dotIndex == -1) {
            return false;
        }

        String domain = afterAt.substring(0, dotIndex);
        String suffix = afterAt.substring(dotIndex + 1);

        if (domain.length() < 1) {
            return false;
        }
        if (suffix.length() < 2) {
            return false;
        }

        return true;
    }

    public boolean isAmountValid(double amount) {
        if (amount < 0) {
            return false;
        }

        // Check decimal places
        String amountStr = Double.toString(amount);
        int dotIndex = amountStr.indexOf('.');
        if (dotIndex != -1) {
            String decimals = amountStr.substring(dotIndex + 1);
            // Remove trailing zeros
            decimals = decimals.replaceAll("0+$", "");
            if (decimals.length() > 2) {
                return false;
            }
        }

        return true;
    }
}

class InsufficientFundsException extends RuntimeException {
    public InsufficientFundsException(String message) {
        super(message);
    }
}
