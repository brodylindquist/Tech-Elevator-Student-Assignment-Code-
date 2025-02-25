package challenge;

import com.techelevator.ReflectionTestHelper;
import com.techelevator.SafeReflection;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import java.lang.reflect.*;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

/**
 * THESE TESTS ARE NOT PART OF THE STUDENT CODE.
 * They exist only to verify the solution challenge code.
 * They must *NOT* be in the com.techelevator package to prevent running in the LMS to score student submissions.
 */
@TestMethodOrder(MethodOrderer.MethodName.class)
public class ChallengeBankAccountTest {

    private final String PACKAGE_NAME = "com.techelevator.challenge";
    private final String BANK_ACCOUNT_CLASS_NAME = "BankAccount";
    private static Class<?> bankAccountClass;

    @BeforeEach
    public void Initialize() {
        try {
            bankAccountClass = Class.forName(PACKAGE_NAME + "." + BANK_ACCOUNT_CLASS_NAME);
        } catch (ClassNotFoundException e) {
            fail(e.getMessage() + " class could not be found. Have you declared it yet? Make sure the class name is '" + BANK_ACCOUNT_CLASS_NAME + "' and the package name is '" + PACKAGE_NAME + "'.");
        }
    }

    @Test
    public void test01_ClassWellFormed() {
        String wellFormedCheck = classWellFormedCheck();
        if (!wellFormedCheck.isEmpty()) {
            fail(wellFormedCheck);
        }
    }

    @Test
    public void test02_HappyPath_Tests() throws InvocationTargetException, IllegalAccessException, InstantiationException, NoSuchMethodException {
        String wellFormedCheck = classWellFormedCheck();
        if (!wellFormedCheck.isEmpty()) {
            fail(BANK_ACCOUNT_CLASS_NAME + " is not well formed. The test01_ClassWellFormed tests must pass first.\r\n\t" + wellFormedCheck);
        }

        // Assert constructors set fields
        String testAccountHolderName = "Tester Testerson";
        String testAccountNumber = "CHK:1234";
        BigDecimal testBalance = new BigDecimal("100.00");

        // Two arg constructor
        Constructor<?> twoArgConstructor = SafeReflection.getConstructor(bankAccountClass, String.class, String.class);
        Object instance = twoArgConstructor.newInstance(testAccountHolderName, testAccountNumber);

        Method twoArgGetAccountHolderName = instance.getClass().getMethod("getAccountHolderName");
        assertEquals(testAccountHolderName, twoArgGetAccountHolderName.invoke(instance),
                BANK_ACCOUNT_CLASS_NAME + " constructor " + BANK_ACCOUNT_CLASS_NAME + "(String, String) does not correctly set the field accountHolderName.");
        Method twoArgGetAccountNumber = instance.getClass().getMethod("getAccountNumber");
        assertEquals(testAccountNumber, twoArgGetAccountNumber.invoke(instance),
                BANK_ACCOUNT_CLASS_NAME + " constructor " + BANK_ACCOUNT_CLASS_NAME + "(String, String) does not correctly set the field accountNumber.");
        Method twoArgGetBalance = instance.getClass().getMethod("getBalance");
        assertEquals(BigDecimal.ZERO, twoArgGetBalance.invoke(instance),
                BANK_ACCOUNT_CLASS_NAME + " constructor " + BANK_ACCOUNT_CLASS_NAME + "(String, String) does not default balance to 0.");

        // Three arg constructor
        Constructor<?> threeArgConstructor = SafeReflection.getConstructor(bankAccountClass, String.class, String.class, BigDecimal.class);
        instance = threeArgConstructor.newInstance(testAccountHolderName, testAccountNumber, testBalance);

        Method threeArgGetAccountHolderName = instance.getClass().getMethod("getAccountHolderName");
        assertEquals(testAccountHolderName, threeArgGetAccountHolderName.invoke(instance),
                BANK_ACCOUNT_CLASS_NAME + " constructor " + BANK_ACCOUNT_CLASS_NAME + "(String, String, BigDecimal) does not correctly set the field accountHolderName.");
        Method threeArgGetAccountNumber = instance.getClass().getMethod("getAccountNumber");
        assertEquals(testAccountNumber, threeArgGetAccountNumber.invoke(instance),
                BANK_ACCOUNT_CLASS_NAME + " constructor " + BANK_ACCOUNT_CLASS_NAME + "(String, String, BigDecimal) does not correctly set the field accountNumber.");
        Method threeArgGetBalance = instance.getClass().getMethod("getBalance");
        assertEquals(testBalance, threeArgGetBalance.invoke(instance),
                BANK_ACCOUNT_CLASS_NAME + " constructor " + BANK_ACCOUNT_CLASS_NAME + "(String, String, BigDecimal) does not correctly set the field balance.");

        // Assert deposit increases balance
        Method deposit = instance.getClass().getMethod("deposit", BigDecimal.class);
        BigDecimal depositParamValue = new BigDecimal("23.00");
        BigDecimal depositExpectedReturnValue = testBalance.add(depositParamValue);
        Object depositActualReturnValue = deposit.invoke(instance, depositParamValue);
        assertEquals(depositExpectedReturnValue, depositActualReturnValue,
                BANK_ACCOUNT_CLASS_NAME + " deposit method fails to increase balance by correct amount. Starting balance: " + testBalance + ", deposit: " + depositParamValue + ", new balance should be " + depositExpectedReturnValue + ".");

        // Assert withdraw decreases balance
        Method withdraw = instance.getClass().getMethod("withdraw", BigDecimal.class);
        BigDecimal withdrawParamValue = new BigDecimal("22.00");
        BigDecimal withdrawExpectedReturnValue = depositExpectedReturnValue.subtract(withdrawParamValue);
        Object withdrawActualReturnValue = withdraw.invoke(instance, withdrawParamValue);
        assertEquals(withdrawExpectedReturnValue, withdrawActualReturnValue,
                BANK_ACCOUNT_CLASS_NAME + " withdraw method fails to decrease balance by correct amount. Starting balance: " + depositExpectedReturnValue + ", withdraw: " + withdrawParamValue + ", new balance should be " + withdrawExpectedReturnValue + ".");
    }

    @Test
    public void test03_EdgeCase_Tests() throws IllegalAccessException, InvocationTargetException, InstantiationException {
        String wellFormedCheck = classWellFormedCheck();
        if (!wellFormedCheck.isEmpty()) {
            fail(BANK_ACCOUNT_CLASS_NAME + " is not well formed. The test01_ClassWellFormed tests must pass first.\r\n\t" + wellFormedCheck);
        }

        Constructor<?> twoArgConstructor = SafeReflection.getConstructor(bankAccountClass, String.class, String.class);
        Constructor<?> threeArgConstructor = SafeReflection.getConstructor(bankAccountClass, String.class, String.class, BigDecimal.class);
        Method deposit = SafeReflection.getMethod(bankAccountClass, "deposit", BigDecimal.class);
        Method withdraw = SafeReflection.getMethod(bankAccountClass, "withdraw", BigDecimal.class);
        Method getBalance = SafeReflection.getMethod(bankAccountClass, "getBalance");

        // Assert two argument constructor defaults balance to 0
        Object bankAccount = twoArgConstructor.newInstance("", "");
        Object balance = getBalance.invoke(bankAccount);
        assertEquals(new BigDecimal("0"), balance, BANK_ACCOUNT_CLASS_NAME + " two argument constructor BankAccount(String, String) does not default balance to 0.");

        // Assert withdraw method can handle 0 balance
        bankAccount = threeArgConstructor.newInstance("", "", new BigDecimal("1.00"));
        withdraw.invoke(bankAccount, new BigDecimal("1.00"));
        balance = getBalance.invoke(bankAccount);
        assertEquals(new BigDecimal("0.00"), balance, BANK_ACCOUNT_CLASS_NAME + " withdraw method fails to decrease balance by correct amount. Starting balance: 1, withdraw: 1, new balance should be 0.");

        // Assert deposit method can handle 0 balance
        bankAccount = threeArgConstructor.newInstance("", "", new BigDecimal("0.00"));
        deposit.invoke(bankAccount, new BigDecimal("1.00"));
        balance = getBalance.invoke(bankAccount);
        assertEquals(new BigDecimal("1.00"), balance, BANK_ACCOUNT_CLASS_NAME + " deposit method fails to increase balance by correct amount. Starting balance: 0, deposit: 1, new balance should be 1.");

        // Assert can't deposit a negative amount
        bankAccount = threeArgConstructor.newInstance("", "", new BigDecimal("100.00"));
        deposit.invoke(bankAccount, new BigDecimal("-10.00"));
        balance = getBalance.invoke(bankAccount);
        assertEquals(new BigDecimal("100.00"), balance, BANK_ACCOUNT_CLASS_NAME + " deposit method fails to prevent negative deposit amount. Starting balance: 100, deposit: -10, balance should remain at 100.");

        // Assert can't withdraw a negative amount
        bankAccount = threeArgConstructor.newInstance("", "", new BigDecimal("100.00"));
        withdraw.invoke(bankAccount, new BigDecimal("-10.00"));
        balance = getBalance.invoke(bankAccount);
        assertEquals(new BigDecimal("100.00"), balance, BANK_ACCOUNT_CLASS_NAME + " withdraw method fails to prevent negative withdraw amount. Starting balance: 100, withdraw: -10, balance should remain at 100.");
    }

    private String classWellFormedCheck() {
        // Assert class exists
        if (bankAccountClass == null) {
            return BANK_ACCOUNT_CLASS_NAME + " class not found. Have you declared it yet? Make sure the class name is '" + BANK_ACCOUNT_CLASS_NAME + "' and the package name is '" + PACKAGE_NAME + "'.";
        }

        if (Modifier.isAbstract(bankAccountClass.getModifiers())) {
            return BANK_ACCOUNT_CLASS_NAME + " class must not be abstract. Remove the 'abstract' modifier on " + BANK_ACCOUNT_CLASS_NAME + ".";
        }

        // Assert constructors exist
        try {
            Constructor<?> twoArgConstructor = bankAccountClass.getConstructor(String.class, String.class);
        } catch (NoSuchMethodException e) {
            return BANK_ACCOUNT_CLASS_NAME + " does not have the required two argument constructor "
                    + BANK_ACCOUNT_CLASS_NAME + "(String, String). Make sure access for the constructor is public.";
        }
        try {
            Constructor<?> threeArgConstructor = bankAccountClass.getConstructor(String.class, String.class, BigDecimal.class);
        } catch (NoSuchMethodException e) {
            return BANK_ACCOUNT_CLASS_NAME + " does not have the required three argument constructor "
                    + BANK_ACCOUNT_CLASS_NAME + "(String, String, BigDecimal). Make sure access for the constructor is public.";
        }

        // Assert fields exist, are of correct type and access
        String fieldCheck = ReflectionTestHelper.checkField(bankAccountClass, "accountHolderName", String.class, ReflectionTestHelper.AccessModifier.Private);
        if (!fieldCheck.isEmpty()) {
            return fieldCheck;
        }
        fieldCheck = ReflectionTestHelper.checkField(bankAccountClass, "accountNumber", String.class, ReflectionTestHelper.AccessModifier.Private);
        if (!fieldCheck.isEmpty()) {
            return fieldCheck;
        }
        fieldCheck = ReflectionTestHelper.checkField(bankAccountClass, "balance", BigDecimal.class, ReflectionTestHelper.AccessModifier.Private);
        if (!fieldCheck.isEmpty()) {
            return fieldCheck;
        }

        // Assert getters and setters for fields
        String methodCheck = ReflectionTestHelper.checkMethod(bankAccountClass, "getAccountHolderName", String.class, true, new Class[]{});
        if (!methodCheck.isEmpty()) {
            return methodCheck;
        }
        methodCheck = ReflectionTestHelper.checkMethod(bankAccountClass, "getAccountNumber", String.class, true, new Class[]{});
        if (!methodCheck.isEmpty()) {
            return methodCheck;
        }
        methodCheck = ReflectionTestHelper.checkMethod(bankAccountClass, "getBalance", BigDecimal.class, true, new Class[]{});
        if (!methodCheck.isEmpty()) {
            return methodCheck;
        }

        Method accountHolderNameSetter = SafeReflection.getMethod(bankAccountClass, "setAccountHolderName", String.class);
        assertNull(accountHolderNameSetter, "BankAccount must not have a setter setAccountHolderName(String)");

        Method accountNumberSetter = SafeReflection.getMethod(bankAccountClass, "setAccountNumber", String.class);
        assertNull(accountNumberSetter, "BankAccount must not have a setter setAccountNumber(String)");

        Method balanceSetter = SafeReflection.getMethod(bankAccountClass, "setBalance", BigDecimal.class);
        assertNull(balanceSetter, "BankAccount must not have a setter setBalance(BigDecimal)");

        methodCheck = ReflectionTestHelper.checkMethod(bankAccountClass, "deposit", BigDecimal.class, true, new Class<?>[]{BigDecimal.class});
        if (!methodCheck.isEmpty()) {
            return methodCheck;
        }

        methodCheck = ReflectionTestHelper.checkMethod(bankAccountClass, "withdraw", BigDecimal.class, true, new Class<?>[]{BigDecimal.class});
        if (!methodCheck.isEmpty()) {
            return methodCheck;
        }

        return "";
    }
}
