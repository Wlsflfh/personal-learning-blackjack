package domain.state;

import domain.card.Card;
import domain.match.MatchResult;
import domain.participant.Hand;

public interface State {

    State draw(Card card);

    State stay();

    int getScore();

    boolean isBust();

    boolean isBlackJack();

    boolean isFinished();

    Hand cards();

    MatchResult judge(State dealerState);

    double profitRate();
}
