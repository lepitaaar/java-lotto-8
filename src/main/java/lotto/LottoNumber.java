package lotto;

import java.util.Objects;

public class LottoNumber {
    private final LottoNumberType type;
    private final Integer number;

    public LottoNumber(Integer number) {
        validateNumberRange(number);
        this.type = LottoNumberType.ORDINARY_NUMBER;
        this.number = number;
    }

    public LottoNumber(LottoNumberType type, Integer number) {
        validateNumberRange(number);
        this.type = type;
        this.number = number;
    }

    private void validateNumberRange(int number) {
        if (number < 1 || number > 45) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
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
    public String toString() {
        return this.number.toString();
    }
}
