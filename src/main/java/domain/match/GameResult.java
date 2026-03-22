package domain.match;

import domain.money.Money;
import domain.participant.Dealer;
import domain.participant.Player;
import domain.participant.Players;

import java.util.LinkedHashMap;
import java.util.Map;

public class GameResult {

    private final Map<Player, MatchResult> results;

    public static GameResult of(Players players, Dealer dealer) {
        return new GameResult(players, dealer);
    }

    private GameResult(Players players, Dealer dealer) {
        this.results = new LinkedHashMap<>();

        for (Player player : players.getPlayers()) {
            results.put(player, player.judge(dealer));
        }
    }

    public Map<Player, Money> calculatePlayersProfit() {
        Map<Player, Money> profit = new LinkedHashMap<>();

        for (Map.Entry<Player, MatchResult> entry : results.entrySet()) {
            Player player = entry.getKey();
            MatchResult matchResult = entry.getValue();

            profit.put(player, player.calculateProfit(matchResult));
        }

        return profit;
    }

    public Money calculateDealerProfit() {
        Money playerProfit = Money.zero();

        for (Money money : calculatePlayersProfit().values()) {
            playerProfit = playerProfit.add(money);
        }

        return playerProfit.negate();
    }
}
