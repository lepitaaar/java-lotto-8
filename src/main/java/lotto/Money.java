package lotto;

public class Money {
    private final Integer initMoney;
    static int DIVIDE_STANDARD = 1_000;

    public Money(int initMoney) {
        this.initMoney = initMoney;
    }

    public Integer getLottoBuyAvailableAmount() {
        return initMoney / DIVIDE_STANDARD;
    }
}
