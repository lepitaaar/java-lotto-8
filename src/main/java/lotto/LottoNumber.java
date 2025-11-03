package lotto;

import java.util.Objects;

public class LottoNumber extends Number {
    private final LottoNumberType type;
    private final Integer number;

    public LottoNumber(Integer number) {
        this.type = LottoNumberType.ORDINARY_NUMBER;
        this.number = number;
    }

    public LottoNumber(LottoNumberType type, Integer number) {
        this.type = type;
        this.number = number;
    }

    public Integer getNumber() {
        return number;
    }

    public LottoNumberType getType() {
        return type;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof LottoNumber lottoNumber)) return false;
        return Objects.equals(this.number, lottoNumber.number);
    }

    @Override
    public int intValue() {
        return this.number;
    }

    @Override
    public long longValue() {
        return this.number;
    }

    @Override
    public float floatValue() {
        return this.number;
    }

    @Override
    public double doubleValue() {
        return this.number;
    }
}
