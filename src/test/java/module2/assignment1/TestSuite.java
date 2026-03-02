package module2.assignment1;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({
        BankAccountTest.class,
        BankTest.class,
        BankAccountParameterizedTest.class,
        TransferParameterizedTest.class
})
class BankSystemTestSuite {
}
