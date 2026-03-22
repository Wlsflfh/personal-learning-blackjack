package domain.state.action;

import domain.match.MatchResult;
import domain.participant.Hand;
import domain.state.Finished;
import domain.state.State;

public class Bust extends Finished {

    public Bust(Hand hand) {
        super(hand);
    }

    @Override
    public int getScore() {
        return hand.calculateScore();
    }

    @Override
    public boolean isBust() {
        return true;
    }

    @Override
    public boolean isBlackJack() {
        return false;
    }

    public MatchResult judge(State dealerState) {
        return MatchResult.LOSE;
    }

    @Override
    public double earningRate() {
        return -1.0;
    }
}
