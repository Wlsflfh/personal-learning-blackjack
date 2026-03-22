package domain.money;

import domain.match.MatchResult;

public class Bet {

    private static final int ZERO = 0;
    private static final int MAX_BET_AMOUNT = 100_000_000;
    private static final double DRAW_PAYOUT_RATIO = 0;
    private static final double LOSE_PAYOUT_RATIO = -1;

    private final Money money;

    public Bet(int amount) {
        validatePositiveAmount(amount);
        validateMaxBetAmount(amount);
        this.money = Money.of(amount);
    }

    public Money calculateProfit(MatchResult result, double profit) {
        if (result == MatchResult.WIN) {
            return money.multiply(profit);
        }

        if (result == MatchResult.DRAW) {
            return money.multiply(DRAW_PAYOUT_RATIO);
        }

        return money.multiply(LOSE_PAYOUT_RATIO);
    }


    private void validatePositiveAmount(int amount) {
        if (amount <= ZERO) {
            throw new IllegalArgumentException(String.format("잘못된 배팅 금액: %d (배팅 금액은 %d보다 커야 합니다.)", amount, ZERO));
        }
    }

    private void validateMaxBetAmount(int amount) {
        if (amount > MAX_BET_AMOUNT) {
            throw new IllegalArgumentException(String.format("잘못된 배팅 금액: %d (배팅 금액은 %d을 초과할 수 없습니다.)", amount, MAX_BET_AMOUNT));
        }
    }

    public Money getMoney() {
        return money;
    }
}
