package br.com.eventhorizon.hackerrank.bit;

import br.com.eventhorizon.common.pa.FastScanner;
import br.com.eventhorizon.common.pa.PA;

/**
 * TODO
 */
public class CountSetBits implements PA {

    private int number;

    private int count;

    private void readInput() {
        FastScanner scanner = new FastScanner(System.in);

        // Read number
        number = scanner.nextInt();
    }

    private void writeOutput() {
        System.out.printf("%d", count);
    }

    @Override
    public void reset() {
        number = 0;
        count = 0;
    }

    @Override
    public void trivialSolution() {
        readInput();
        trivialSolutionImpl();
        writeOutput();
    }

    private void trivialSolutionImpl() {
        while (number > 0) {
            number = number & (number - 1);
            count++;
        }
    }

    @Override
    public void finalSolution() {
        readInput();
        finalSolutionImpl();
        writeOutput();
    }

    private void finalSolutionImpl() {
        while (number > 0) {
            count += (number & 0x1);
            number >>>= 1;
        }
    }
}
