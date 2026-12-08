package com.romanpulov.violetnotecore.Model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TestLabelType {
    @Test
    void testFromCodeOutOfScope() {
        var resultMinusOne = LabelType.fromCode(-1);
        Assertions.assertFalse(resultMinusOne.isPresent());
        Assertions.assertNull(LabelType.fromCode(-1).orElse(null));


        var result0 = LabelType.fromCode(0);
        Assertions.assertFalse(result0.isPresent());

        var result200 = LabelType.fromCode(200);
        Assertions.assertFalse(result200.isPresent());
    }

    @Test
    void testFromCodeValid() {
        Assertions.assertEquals(LabelType.METER, LabelType.fromCode(1).orElseThrow());
        Assertions.assertEquals(LabelType.MAIN, LabelType.fromCode(2).orElseThrow());
    }
}
