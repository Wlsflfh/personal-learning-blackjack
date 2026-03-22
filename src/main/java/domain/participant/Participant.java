package domain.participant;

import domain.card.Card;
import domain.match.MatchResult;
import domain.state.State;
import domain.state.action.Hit;

import java.util.List;

public abstract class Participant {

    private State state;

    protected Participant() {
        this.state = new Hit(new Hand());
    }

    public void receive(Card card) {
        state = state.draw(card);
    }

    public void stay() {
        if (!state.isFinished()) {
            state = state.stay();
        }
    }

    public boolean isFinished() {
        return state.isFinished();
    }

    public MatchResult judge(Participant dealer) {
        return state.judge(dealer.state);
    }

    public int getScore() {
        return state.getScore();
    }

    public List<Card> getCards() {
        return state.cards().getCards();
    }

    public double getProfitRate() {
        return state.profitRate();
    }
}
