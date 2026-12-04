package ir.moke.git.dto.gitea;

import com.fasterxml.jackson.annotation.JsonCreator;

import java.util.Arrays;

public enum Visibility {
    PUBLIC,
    LIMITED,
    PRIVATE;

    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static Visibility fromValue(String value) {
        return Arrays.stream(Visibility.values())
                .filter(item -> item.name().equalsIgnoreCase(value))
                .findFirst()
                .orElse(null);
    }
}
