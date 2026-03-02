package module2.exercise4;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({
        OrderTest.class,
        PaymentServiceTest.class,

})
public class TestSuite {
}

