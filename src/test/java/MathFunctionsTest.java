import net.jqwik.api.*;

class MathFunctionsTest {

    @Property
    void multiplyByTwoPreservesRelation(@ForAll int number) {
        int result = MathFunctions.multiplyByTwo(number);
        if (number >= 0) {
            Assertions.assertThat(result).isGreaterThanOrEqualTo(number);
        } else {
            Assertions.assertThat(result).isLessThanOrEqualTo(number);
        }
    }

    @Property
    void multiplyByTwoWithRandomValues(@ForAll int number) {
        int result = MathFunctions.multiplyByTwo(number);
        Assertions.assertThat(result).isEqualTo(number * 2);
    }

    @Property
    void evenNumberStaysEven(@ForAll("evenNumbers") int number) {
        int result = MathFunctions.multiplyByTwo(number);
        Assertions.assertThat(result % 2).isEqualTo(0);
    }

    @Provide
    Arbitrary<Integer> evenNumbers() {
        return Arbitraries.integers().filter(n -> n % 2 == 0);
    }
}