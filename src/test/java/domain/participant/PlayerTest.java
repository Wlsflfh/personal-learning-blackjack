package domain.participant;

import domain.match.MatchResult;
import domain.card.Card;
import domain.card.Rank;
import domain.card.Suit;
import domain.money.Bet;
import domain.money.Money;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Stream;

class PlayerTest {

    @Test
    @DisplayName("hit 처리 시, 1장을 뽑는다.")
    void Hand에_1장_추가() {
        // given
        Player player = new Player(new Name("pobi"), new Bet(10000));

        // when
        player.receive(new Card(Rank.ACE, Suit.DIAMOND));

        // then
        Assertions.assertEquals(player.getCards().size(), 1);
    }

    @ParameterizedTest
    @DisplayName("플레이어의 승패 결과에 따라 수익을 계산한다.")
    @MethodSource("profitTestSource")
    void calculateProfitTest(List<Card> playerCards, List<Card> dealerCards, MatchResult matchResult, int expectedProfit) {
        // given
        Player player = new Player(new Name("pobi"), new Bet(3000));
        Dealer dealer = new Dealer();

        for (Card playerCard : playerCards) {
            player.receive(playerCard);
        }
        for (Card dealerCard : dealerCards) {
            dealer.receive(dealerCard);
        }

        // when
        player.stay();
        dealer.stay();

        player.judge(dealer);
        Money profit = player.calculateProfit(matchResult);

        // then
        Assertions.assertEquals(profit.getAmount(), new BigDecimal(expectedProfit));
    }

    static Stream<Arguments> profitTestSource() {
        return Stream.of(
                // WIN (플레이어 20 vs 딜러 18)
                Arguments.of(
                        List.of(new Card(Rank.JACK, Suit.DIAMOND), new Card(Rank.JACK, Suit.HEART)),
                        List.of(new Card(Rank.NINE, Suit.DIAMOND), new Card(Rank.NINE, Suit.HEART)),
                        MatchResult.WIN,
                        3000
                ),

                // DRAW (20 vs 20)
                Arguments.of(
                        List.of(new Card(Rank.JACK, Suit.DIAMOND), new Card(Rank.JACK, Suit.HEART)),
                        List.of(new Card(Rank.KING, Suit.DIAMOND), new Card(Rank.TEN, Suit.HEART)),
                        MatchResult.DRAW,
                        0
                ),

                // LOSE (18 vs 20)
                Arguments.of(
                        List.of(new Card(Rank.NINE, Suit.DIAMOND), new Card(Rank.NINE, Suit.HEART)),
                        List.of(new Card(Rank.JACK, Suit.DIAMOND), new Card(Rank.JACK, Suit.HEART)),
                        MatchResult.LOSE,
                        -3000
                )
        );
    }

    @Test
    @DisplayName("블랙잭은 배팅금액의 1.5배를 환급받는다.")
    void calculateProfit_BlackJackTest() {
        // given
        Player player = new Player(new Name("pobi"), new Bet(3000));

        player.receive(new Card(Rank.ACE, Suit.CLOVER));
        player.receive(new Card(Rank.JACK, Suit.SPADE));
        // when
        Money profit = player.calculateProfit(MatchResult.WIN);

        // then
        Assertions.assertEquals(Money.of(4500), profit);
    }
}
