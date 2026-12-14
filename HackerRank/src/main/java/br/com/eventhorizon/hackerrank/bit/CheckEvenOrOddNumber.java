package br.com.eventhorizon.hackerrank.bit;

import br.com.eventhorizon.common.pa.FastScanner;
import br.com.eventhorizon.common.pa.PA;

/**
 * TODO
 */
public class CheckEvenOrOddNumber implements PA {

    private int number;

    private boolean even;

    private void readInput() {
        FastScanner scanner = new FastScanner(System.in);

        // Read number
        number = scanner.nextInt();
    }

    private void writeOutput() {
        System.out.printf("%s ", even ? "EVEN" : "ODD");
    }

    @Override
    public void reset() {
        // Do nothing
    }

    @Override
    public void trivialSolution() {
        readInput();
        trivialSolutionImpl();
        writeOutput();
    }

    private void trivialSolutionImpl() {
        even = number % 2 == 0;
    }

    @Override
    public void finalSolution() {
        readInput();
        finalSolutionImpl();
        writeOutput();
    }

    private void finalSolutionImpl() {
        even = (number & 0x1) == 0;
    }
}
