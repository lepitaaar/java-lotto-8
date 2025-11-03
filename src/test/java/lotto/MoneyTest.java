package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class MoneyTest {
    @ParameterizedTest
    @DisplayName("돈은 0이하가 될 수 없다.")
    @ValueSource(ints = {0,-1,-2})
    void money_must_positive_integer(int money) {
        assertThatThrownBy(() -> new Money(money))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("돈은 천원으로 나누어 떨어진다.")
    void 돈은_천원으로_나누어_떨어진다() {
        assertThatThrownBy(() -> new Money(1540))
                .isInstanceOf(IllegalArgumentException.class);
    }

}