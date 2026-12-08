package com.romanpulov.violetnotecore.Model;

import java.util.Arrays;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public enum LabelType {
    METER(1),
    MAIN(2),
    ATTENTION(3),
    QUESTION(4);

    private static final Map<Integer, LabelType> BY_CODE = Arrays.stream(values())
            .collect(Collectors.toUnmodifiableMap(LabelType::getCode, Function.identity()));

    private final int code;

    public int getCode() {
        return code;
    }

    LabelType(int code) {
        this.code = code;
    }

    public static Optional<LabelType> fromCode(int code) {
        return Optional.ofNullable(BY_CODE.get(code));
    }
}
