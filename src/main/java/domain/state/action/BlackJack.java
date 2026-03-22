package domain.state.action;

import domain.match.MatchResult;
import domain.participant.Hand;
import domain.state.Finished;
import domain.state.State;

public class BlackJack extends Finished {

    public BlackJack(Hand hand) {
        super(hand);
    }

    @Override
    public int getScore() {
        return hand.calculateScore();
    }

    @Override
    public boolean isBust() {
        return false;
    }

    @Override
    public boolean isBlackJack() {
        return true;
    }

    @Override
    public MatchResult judge(State dealerState) {
        if (dealerState.isBlackJack()) {
            return MatchResult.DRAW;
        }

        return MatchResult.WIN;
    }

    @Override
    public double earningRate() {
        return 1.5;
    }
}
