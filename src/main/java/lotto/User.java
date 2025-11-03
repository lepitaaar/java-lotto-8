package lotto;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

public class User {
    private final List<Lotto> boughtLotto = new ArrayList<>();
    private final Money money;

    public User(int initMoney) {
        this.money = new Money(initMoney);
        this.buyLottoReceipt(this.money.getLottoBuyAvailableAmount());
    }

    private void buyLottoReceipt(int amount) {
        for (int i = 0; i < amount; i++) {
            List<LottoNumber> randomNumbers = Randoms.pickUniqueNumbersInRange(1, 45, 6)
                    .stream()
                    .map(LottoNumber::new)
                    .toList();
            boughtLotto.add(new Lotto(randomNumbers));
        }
    }

    public List<Lotto> getBoughtLotto() {
        return this.boughtLotto;
    }
}
