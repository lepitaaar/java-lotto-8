package lotto.reward;

import lotto.Money;

public interface RewardCondition {
    public Money getReward(int ordinaryNumberCount, int bonusNumberCount);
}
