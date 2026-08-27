import org.junit.Assert;
import org.junit.Test;

public class RationalTest {
    @Test
    public void defaultConstructorCreatesZero() {
        Rational value = new Rational();
        Assert.assertEquals(0, value.numerator);
        Assert.assertEquals(1, value.denominator);
    }

    @Test
    public void parameterizedConstructorReducesFraction() throws Rational.Illegal {
        Assert.assertEquals("2/3", new Rational(8, 12).toString());
    }

    @Test
    public void parameterizedConstructorNormalizesNegativeDenominator() throws Rational.Illegal {
        Assert.assertEquals("-2/3", new Rational(2, -3).toString());
    }

    @Test
    public void parameterizedConstructorNormalizesZero() throws Rational.Illegal {
        Assert.assertEquals("0/1", new Rational(0, -9).toString());
    }

    @Test
    public void parameterizedConstructorRejectsZeroDenominator() {
        try {
            new Rational(1, 0);
            Assert.fail("A zero denominator must be rejected");
        } catch (Rational.Illegal expected) {
            Assert.assertNotNull(expected.reason);
        }
    }

    @Test
    public void addFractionsWithDifferentDenominators() throws Rational.Illegal {
        Rational value = new Rational(1, 2);
        value.add(new Rational(1, 4));
        Assert.assertEquals("3/4", value.toString());
    }

    @Test
    public void addInverseFractionsProducesZero() throws Rational.Illegal {
        Rational value = new Rational(2, 5);
        value.add(new Rational(-2, 5));
        Assert.assertEquals("0/1", value.toString());
    }

    @Test
    public void subtractProducesNegativeResult() throws Rational.Illegal {
        Rational value = new Rational(1, 4);
        value.subtract(new Rational(1, 2));
        Assert.assertEquals("-1/4", value.toString());
    }

    @Test
    public void subtractEqualFractionsProducesZero() throws Rational.Illegal {
        Rational value = new Rational(3, 7);
        value.subtract(new Rational(3, 7));
        Assert.assertEquals("0/1", value.toString());
    }

    @Test
    public void multiplyReducesResult() throws Rational.Illegal {
        Rational value = new Rational(-2, 3);
        value.multiply(new Rational(9, 4));
        Assert.assertEquals("-3/2", value.toString());
    }

    @Test
    public void multiplyByZeroProducesZero() throws Rational.Illegal {
        Rational value = new Rational(7, 9);
        value.multiply(new Rational(0, 5));
        Assert.assertEquals("0/1", value.toString());
    }

    @Test
    public void divideByNonZeroFraction() throws Rational.Illegal {
        Rational value = new Rational(2, 3);
        value.divide(new Rational(-4, 5));
        Assert.assertEquals("-5/6", value.toString());
    }

    @Test(expected = ArithmeticException.class)
    public void divideByZeroFractionIsRejected() throws Rational.Illegal {
        new Rational(2, 3).divide(new Rational(0, 1));
    }

    @Test
    public void equalsAcceptsEquivalentReducedFractions() throws Rational.Illegal {
        Assert.assertEquals(new Rational(1, 2), new Rational(2, 4));
    }

    @Test
    public void equalsRejectsDifferentFraction() throws Rational.Illegal {
        Assert.assertNotEquals(new Rational(1, 2), new Rational(2, 3));
    }

    @Test
    public void equalsRejectsNullAndDifferentObjectType() throws Rational.Illegal {
        Rational value = new Rational(1, 2);
        Assert.assertNotEquals(value, null);
        Assert.assertNotEquals(value, "1/2");
    }

    @Test
    public void equalRationalsHaveEqualHashCodes() throws Rational.Illegal {
        Assert.assertEquals(new Rational(1, 2).hashCode(), new Rational(2, 4).hashCode());
    }

    @Test
    public void compareToCoversLessEqualAndGreaterPartitions() throws Rational.Illegal {
        Rational half = new Rational(1, 2);
        Assert.assertEquals(-1, half.compareTo(new Rational(3, 4)));
        Assert.assertEquals(0, half.compareTo(new Rational(2, 4)));
        Assert.assertEquals(1, half.compareTo(new Rational(-1, 2)));
    }

    @Test(expected = IllegalArgumentException.class)
    public void compareToRejectsNonRationalObject() throws Rational.Illegal {
        new Rational(1, 2).compareTo("1/2");
    }

    @Test
    public void toStringReturnsCanonicalFraction() throws Rational.Illegal {
        Assert.assertEquals("-3/5", new Rational(9, -15).toString());
    }
}
