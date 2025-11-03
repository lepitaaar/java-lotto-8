package lotto.reward;

import lotto.Money;

public class StandardRewardCondition implements RewardCondition {
    /**
     * 1등: 6개 번호 일치 / 2,000,000,000원
     * 2등: 5개 번호 + 보너스 번호 일치 / 30,000,000원
     * 3등: 5개 번호 일치 / 1,500,000원
     * 4등: 4개 번호 일치 / 50,000원
     * 5등: 3개 번호 일치 / 5,000원
     */
    @Override
    public Money getReward(int ordinaryNumberCount, int bonusNumberCount) {
        int totalCount = ordinaryNumberCount + bonusNumberCount;
        if (totalCount >= 6) return new Money(2_000_000_000);
        if (ordinaryNumberCount == 5 && bonusNumberCount == 1) return new Money(30_000_000);
        if (totalCount == 5) return new Money(1_500_000);
        if (totalCount == 4) return new Money(50_000);
        if (totalCount == 3) return new Money(5_000);
        return new Money(0);
    }
}
