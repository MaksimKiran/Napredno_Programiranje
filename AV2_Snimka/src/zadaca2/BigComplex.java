package zadaca2;


import java.math.BigDecimal;

public class BigComplex {
    private BigDecimal realPart;
    private BigDecimal imaginaryPart;

    public BigComplex(BigDecimal realPart, BigDecimal imaginaryPart) {
        this.realPart = realPart;
        this.imaginaryPart = imaginaryPart;
    }

    public BigComplex(){};

    @Override
    public String toString() {
        return "BigComplex{" +
                "realPart=" + realPart +
                ", imaginaryPart=" + imaginaryPart +
                '}';
    }

    public BigComplex add(BigComplex complexNumber) {
        return new BigComplex(this.realPart.add(complexNumber.realPart), this.imaginaryPart.add(complexNumber.imaginaryPart));
    }
}
