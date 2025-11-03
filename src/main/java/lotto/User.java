package lotto;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

public class User {
    private final List<Lotto> boughtLotto = new ArrayList<>();
    private final Money money;

    public User(int initMoney) {
        this.money = new Money(initMoney);
    }

    private void buyLottoReceipt(int amount) {
        for (int i = 0; i < amount; i++) {
            List<Integer> randomNumbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
            boughtLotto.add(new Lotto(randomNumbers));
        }
    }
}
