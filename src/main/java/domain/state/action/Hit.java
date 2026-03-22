package domain.state.action;

import domain.card.Card;
import domain.match.MatchResult;
import domain.participant.Hand;
import domain.state.Running;
import domain.state.State;

public class Hit extends Running {

    private static final String CANNOT_ACTION_IN_RUNNING_STATE = "아직 게임이 진행중입니다.";

    public Hit(Hand hand) {
        super(hand);
    }

    @Override
    public State draw(Card card) {
        hand.receive(card);

        if (hand.isBust()) {
            return new Bust(hand);
        }

        if (hand.isBlackJack()) {
            return new BlackJack(hand);
        }

        if (hand.isMaxScore()) {
            return stay();
        }

        return new Hit(hand);
    }

    @Override
    public boolean isBust() {
        return false;
    }

    @Override
    public boolean isBlackJack() {
        return false;
    }

    @Override
    public MatchResult judge(State dealerState) {
        throw new IllegalStateException(CANNOT_ACTION_IN_RUNNING_STATE);
    }

    @Override
    public State stay() {
        return new Stay(hand);
    }

    @Override
    public int getScore() {
        return hand.calculateScore();
    }
}
