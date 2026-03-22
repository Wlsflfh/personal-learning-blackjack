package domain.state.action;

import domain.match.MatchResult;
import domain.participant.Hand;
import domain.state.Finished;
import domain.state.State;

public class Stay extends Finished {

    public Stay(Hand hand) {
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
        return false;
    }

    @Override
    public MatchResult judge(State dealerState) {
        if (dealerState.isBust()) {
            return MatchResult.WIN;
        }

        if (dealerState.isBlackJack()) {
            return MatchResult.LOSE;
        }

        int myScore = this.getScore();
        int dealerScore = dealerState.getScore();

        if (myScore > dealerScore) {
            return MatchResult.WIN;
        }

        if (myScore == dealerScore) {
            return MatchResult.DRAW;
        }

        return MatchResult.LOSE;
    }

    @Override
    public double earningRate() {
        return 1.0;
    }
}
