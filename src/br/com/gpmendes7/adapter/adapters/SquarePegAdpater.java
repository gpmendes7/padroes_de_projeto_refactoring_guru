package br.com.gpmendes7.adapter.adapters;

import br.com.gpmendes7.adapter.round.RoundPeg;
import br.com.gpmendes7.adapter.square.SquarePeg;

public class SquarePegAdpater extends RoundPeg {

    private SquarePeg peg;

    public SquarePegAdpater(SquarePeg peg) {
        this.peg = peg;
    }

    @Override
    public double getRadius() {
        double result;
        result = (Math.sqrt(Math.pow((peg.getWidth() / 2), 2) * 2));
        return result;
    }

}
