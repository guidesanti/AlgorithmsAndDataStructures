package br.com.eventhorizon.hackerrank.bit;

import br.com.eventhorizon.common.pa.FastScanner;
import br.com.eventhorizon.common.pa.PA;

/**
 * TODO
 */
public class ReverseBits implements PA {

    private int number;

    private int reversed;

    private void readInput() {
        FastScanner scanner = new FastScanner(System.in);

        // Read number
        number = scanner.nextInt();
    }

    private void writeOutput() {
        System.out.printf("%d", reversed);
    }

    @Override
    public void reset() {
        number = 0;
        reversed = 0;
    }

    @Override
    public void trivialSolution() {
        readInput();
        trivialSolutionImpl();
        writeOutput();
    }

    private void trivialSolutionImpl() {
        reversed = Integer.reverse(number);
    }

    @Override
    public void finalSolution() {
        readInput();
        finalSolutionImpl();
        writeOutput();
    }

    private void finalSolutionImpl() {
        while (number > 0) {
            reversed <<= 1;
            reversed |= ((number + 1) & 1);
            number >>>= 1;
        }
    }
}
