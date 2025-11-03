package lotto;

public class Money {
    private final Integer initMoney;
    private Integer currentMoney;
    static int DIVIDE_STANDARD = 1_000;

    public Money(int initMoney) {
        if (initMoney % DIVIDE_STANDARD != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
        }
        this.initMoney = initMoney;
        this.currentMoney = initMoney;
    }

    public Integer getLottoBuyAvailableAmount() {
        return initMoney / DIVIDE_STANDARD;
    }

    public void addMoney(Money money) {
        currentMoney += money.getMoney();
    }

    public Integer getMoney() {
        return currentMoney;
    }

    public Double getRateOfReturn() {
        double roi = (double) (currentMoney - initMoney) / initMoney * 100;
        return Math.round(roi * 100) / 100.0;
    }
}
