package domain.state;

import domain.card.Card;
import domain.participant.Hand;

public abstract class Finished extends Started {

    private static final String CANNOT_ACTION_IN_FINISHED_STATE = "게임이 이미 종료되어 %s을 수행할 수 없습니다.";

    public Finished(Hand hand) {
        super(hand);
    }

    @Override
    public boolean isFinished() {
        return true;
    }

    @Override
    public State draw(Card card) {
        throw new IllegalStateException(String.format(CANNOT_ACTION_IN_FINISHED_STATE, "draw"));
    }

    @Override
    public State stay() {
        throw new IllegalStateException(String.format(CANNOT_ACTION_IN_FINISHED_STATE, "stay"));
    }

    @Override
    public double profitRate() {
        return earningRate();
    }

    public abstract double earningRate();
}
