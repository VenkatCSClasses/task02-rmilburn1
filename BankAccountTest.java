import org.junit.Test;
import static org.junit.Assert.*;

public class BankAccountTest {

    @Test
    public void getBalanceTest_ValidBalanceMiddleCase1() {
        BankAccount account = new BankAccount("a@b.com", 200);
        assertEquals(200.0, account.getBalance(), 0.001);
    }

    @Test
    public void getBalanceTest_ValidBalanceEdgeCase() {
        BankAccount account = new BankAccount("a@b.com", 0);
        assertEquals(0.0, account.getBalance(), 0.001);
    }

    @Test
    public void getBalanceTest_ValidBalanceMiddleCase2() {
        BankAccount account = new BankAccount("a@b.com", 200.00);
        assertEquals(200.0, account.getBalance(), 0.001);
    }

    @Test
    public void getBalanceTest_ValidBalanceEdgeCase2() {
        BankAccount account = new BankAccount("a@b.com", 0.00);
        assertEquals(0.0, account.getBalance(), 0.001);
    }

    @Test
    public void withdrawTest_ValidMiddleCase() {
        BankAccount account = new BankAccount("a@b.com", 200);
        account.withdraw(100);
        assertEquals(100.0, account.getBalance(), 0.001);
    }

    @Test(expected = InsufficientFundsException.class)
    public void withdrawTest_InvalidMiddleCase() {
        BankAccount account = new BankAccount("a@b.com", 200);
        account.withdraw(300);
    }

    @Test
    public void withdrawTest_BorderCasePositiveAndLessThanBalance() {
        BankAccount account = new BankAccount("a@b.com", 100);
        account.withdraw(0.01);
        assertEquals(99.99, account.getBalance(), 0.001);
    }

    @Test
    public void withdrawTest_MiddleCasePositiveAndLessThanBalance() {
        BankAccount account = new BankAccount("a@b.com", 99.99);
        account.withdraw(10);
        assertEquals(89.99, account.getBalance(), 0.001);
    }

    @Test
    public void withdrawTest_BorderCaseAllFundsWithdrawn() {
        BankAccount account = new BankAccount("a@b.com", 89.99);
        account.withdraw(89.99);
        assertEquals(0.0, account.getBalance(), 0.001);
    }

    @Test
    public void isEmailValidTest_ValidCase() {
        BankAccount account = new BankAccount("a@b.com", 200);
        assertTrue(account.isEmailValid("a@b.com"));
    }

    @Test
    public void isEmailValidTest_InvalidCaseSpecialCharacter() {
        BankAccount account = new BankAccount("a@b.com", 200);
        assertFalse(account.isEmailValid("!a@b.com"));
    }

    @Test
    public void isEmailValidTest_InvalidCaseRepeatedSpecialCharacter() {
        BankAccount account = new BankAccount("a@b.com", 200);
        assertFalse(account.isEmailValid("a..b@c.com"));
    }

    @Test
    public void isEmailValidTest_InvalidCaseDomainTooShort() {
        BankAccount account = new BankAccount("a@b.com", 200);
        assertFalse(account.isEmailValid("a@b.c"));
    }

    @Test
    public void isEmailValidTest_InvalidCaseTwoAtSymbols() {
        BankAccount account = new BankAccount("a@b.com", 200);
        assertFalse(account.isEmailValid("a@b@c.com"));
    }

    @Test
    public void isEmailValidTest_InvalidCaseSpace() {
        BankAccount account = new BankAccount("a@b.com", 200);
        assertFalse(account.isEmailValid("a b@c.com"));
    }

    @Test
    public void isEmailValidTest_InvalidCaseNoDomain() {
        BankAccount account = new BankAccount("a@b.com", 200);
        assertFalse(account.isEmailValid("a@"));
    }

    @Test
    public void isEmailValidTest_InvalidCaseNoPrefix() {
        BankAccount account = new BankAccount("a@b.com", 200);
        assertFalse(account.isEmailValid("@b.com"));
    }

    @Test
    public void constructorTest_Email() {
        BankAccount account = new BankAccount("a@b.com", 200);
        assertEquals("a@b.com", account.getEmail());
    }

    @Test
    public void constructorTest_Balance() {
        BankAccount account = new BankAccount("a@b.com", 200);
        assertEquals(200.0, account.getBalance(), 0.001);
    }

    @Test
    public void constructorTest_BalanceFalse() {
        BankAccount account = new BankAccount("a@b.com", 200);
        assertNotEquals(100.0, account.getBalance(), 0.001);
    }

    @Test
    public void isAmountValidTest_Valid() {
        BankAccount account = new BankAccount("a@b.com", 200);
        assertTrue(account.isAmountValid(200));
    }

    @Test
    public void isAmountValidTest_Negative() {
        BankAccount account = new BankAccount("a@b.com", 200);
        assertFalse(account.isAmountValid(-1));
    }

    @Test
    public void isAmountValidTest_NegativeDecimals() {
        BankAccount account = new BankAccount("a@b.com", 200);
        assertFalse(account.isAmountValid(-0.05));
    }

    @Test
    public void isAmountValidTest_TooManyDecimals() {
        BankAccount account = new BankAccount("a@b.com", 200);
        assertFalse(account.isAmountValid(0.055));
    }

    @Test
    public void isAmountValidTest_ManyZeroesAcceptable() {
        BankAccount account = new BankAccount("a@b.com", 200);
        assertTrue(account.isAmountValid(1.00000));
    }

    @Test
    public void depositTest_Valid() {
        BankAccount account = new BankAccount("a@b.com", 100);
        account.deposit(100);
        assertEquals(200.0, account.getBalance(), 0.001);
    }

    @Test
    public void depositTest_Invalid() {
        BankAccount account = new BankAccount("a@b.com", 200);
        account.deposit(100);
        assertNotEquals(50.0, account.getBalance(), 0.001);
    }

    @Test
    public void depositTest_ValidDecimal() {
        BankAccount account = new BankAccount("a@b.com", 300);
        account.deposit(5.50);
        assertEquals(305.5, account.getBalance(), 0.001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void depositTest_InvalidInputNegative() {
        BankAccount account = new BankAccount("a@b.com", 300);
        account.deposit(-5);
    }

    @Test(expected = IllegalArgumentException.class)
    public void depositTest_InvalidInputTooManyDecimals() {
        BankAccount account = new BankAccount("a@b.com", 300);
        account.deposit(0.001);
    }

    @Test
    public void transferTest_Valid() {
        BankAccount account1 = new BankAccount("a@b.com", 100);
        BankAccount account2 = new BankAccount("c@d.com", 100);
        account1.transfer(10, account2);
        assertEquals(90.0, account1.getBalance(), 0.001);
        assertEquals(110.0, account2.getBalance(), 0.001);
    }

    @Test
    public void transferTest_ValidDecimal() {
        BankAccount account1 = new BankAccount("a@b.com", 100);
        BankAccount account2 = new BankAccount("c@d.com", 100);
        account1.transfer(0.50, account2);
        assertEquals(99.50, account1.getBalance(), 0.001);
        assertEquals(100.50, account2.getBalance(), 0.001);
    }

    @Test(expected = InsufficientFundsException.class)
    public void transferTest_Invalid() {
        BankAccount account1 = new BankAccount("a@b.com", 100);
        BankAccount account2 = new BankAccount("c@d.com", 100);
        account1.transfer(1000, account2);
    }

    @Test(expected = IllegalArgumentException.class)
    public void transferTest_InvalidNegative() {
        BankAccount account1 = new BankAccount("a@b.com", 100);
        BankAccount account2 = new BankAccount("c@d.com", 100);
        account1.transfer(-5, account2);
    }

    @Test
    public void transferTest_ValidSmallAmount() {
        BankAccount account1 = new BankAccount("a@b.com", 100);
        BankAccount account2 = new BankAccount("c@d.com", 100);
        account1.transfer(0.01, account2);
        assertEquals(99.99, account1.getBalance(), 0.001);
        assertEquals(100.01, account2.getBalance(), 0.001);
    }
}
