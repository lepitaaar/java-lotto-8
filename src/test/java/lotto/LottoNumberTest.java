package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LottoNumberTest {

    @DisplayName("숫자가 같으면 동일하다")
    @Test
    void equal_test() {
        LottoNumber number1 = new LottoNumber(LottoNumberType.ORDINARY_NUMBER, 1);
        LottoNumber number2 = new LottoNumber(LottoNumberType.ORDINARY_NUMBER, 1);
        LottoNumber number3 = new LottoNumber(LottoNumberType.BONUS_NUMBER, 1);
        assertEquals(number1, number2);
        assertEquals(number1, number3);
    }

}