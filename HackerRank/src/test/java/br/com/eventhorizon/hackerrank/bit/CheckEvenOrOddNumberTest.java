package br.com.eventhorizon.hackerrank.bit;

import br.com.eventhorizon.common.pa.test.PATestBase;
import br.com.eventhorizon.common.pa.test.PATestSettings;
import br.com.eventhorizon.common.pa.test.PATestType;
import br.com.eventhorizon.common.utils.Utils;

import java.util.Objects;

public class CheckEvenOrOddNumberTest extends PATestBase {

    private static final String SIMPLE_DATA_SET = "src/test/resources/bit/check-even-or-odd-number.csv";

    protected CheckEvenOrOddNumberTest() {
        super(new CheckEvenOrOddNumber(), PATestSettings.builder()
                .simpleDataSetCsvFilePath(SIMPLE_DATA_SET)
                .timeLimitTestEnabled(false)
                .compareTestEnabled(true)
                .stressTestEnabled(true)
                .build());
    }

    @Override
    protected String generateInput(PATestType paTestType, StringBuilder expectedOutput) {
        var number = Utils.getRandomInteger(0, Integer.MAX_VALUE);
        String input = String.valueOf(number);
        if (Objects.nonNull(expectedOutput)) {
            expectedOutput.append(number % 2 == 0 ? "EVEN" : "ODD");
        }
        return input;
    }
}
