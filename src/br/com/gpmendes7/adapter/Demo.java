package br.com.gpmendes7.adapter;

import br.com.gpmendes7.adapter.adapters.SquarePegAdpater;
import br.com.gpmendes7.adapter.round.RoundHole;
import br.com.gpmendes7.adapter.round.RoundPeg;
import br.com.gpmendes7.adapter.square.SquarePeg;

public class Demo {

    public static void main(String[] args) {
        RoundHole hole = new RoundHole(5);
        RoundPeg rpeg = new RoundPeg(5);
        if(hole.fits(rpeg)) {
            System.out.println("Round peg r5 fits round hole r5.");
        }

        SquarePeg smallSqPeg = new SquarePeg(2);
        SquarePeg largeSqPeg = new SquarePeg(20);

        //hole.fits(smallSqPeg); // Não compila

        SquarePegAdpater smallSqPegAdpater = new SquarePegAdpater(smallSqPeg);
        SquarePegAdpater largeSqPegAdpater = new SquarePegAdpater(largeSqPeg);
        if(hole.fits(smallSqPegAdpater)) {
            System.out.println("Square peg w2 fits round hole r5.");
        }
        if(!hole.fits(largeSqPegAdpater)) {
            System.out.println("Square peg w20 does not fit round hole r5.");
        }
    }

}
