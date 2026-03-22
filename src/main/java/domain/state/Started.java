package domain.state;

import domain.participant.Hand;

public abstract class Started implements State {

    protected final Hand hand;

    public Started(Hand hand) {
        this.hand = hand;
    }

    @Override
    public Hand cards() {
        return hand;
    }
}
