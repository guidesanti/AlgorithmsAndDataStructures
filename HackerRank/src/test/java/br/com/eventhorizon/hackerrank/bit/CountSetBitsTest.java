package br.com.eventhorizon.hackerrank.bit;

import br.com.eventhorizon.common.pa.test.PATestBase;
import br.com.eventhorizon.common.pa.test.PATestSettings;
import br.com.eventhorizon.common.pa.test.PATestType;
import br.com.eventhorizon.common.utils.Utils;

public class CountSetBitsTest extends PATestBase {

    private static final String SIMPLE_DATA_SET = "src/test/resources/bit/count-set-bits.csv";

    protected CountSetBitsTest() {
        super(new CountSetBits(), PATestSettings.builder()
                .simpleDataSetCsvFilePath(SIMPLE_DATA_SET)
                .timeLimitTestEnabled(false)
                .compareTestEnabled(true)
                .stressTestEnabled(false)
                .build());
    }

    @Override
    protected String generateInput(PATestType paTestType, StringBuilder expectedOutput) {
        return ""  + Utils.getRandomInteger(0, Integer.MAX_VALUE);
    }
}
