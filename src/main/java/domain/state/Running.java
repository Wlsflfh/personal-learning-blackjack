package domain.state;

import domain.participant.Hand;

public abstract class Running extends Started {

    private static final String CANNOT_ACTION_IN_RUNNING_STATE = "아직 게임이 진행중입니다.";

    public Running(Hand hand) {
        super(hand);
    }

    @Override
    public boolean isFinished() {
        return false;
    }

    @Override
    public double profitRate() {
        throw new IllegalStateException(CANNOT_ACTION_IN_RUNNING_STATE);
    }
}
