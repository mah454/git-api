package ir.moke.git.dto.gitea;

import com.fasterxml.jackson.annotation.JsonCreator;

import java.util.Arrays;

public enum AccessLevelName {
    NONE,
    READ,
    WRITE,
    ADMIN,
    OWNER;

    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static AccessLevelName fromValue(String value) {
        return Arrays.stream(AccessLevelName.values())
                .filter(item -> item.name().equalsIgnoreCase(value))
                .findFirst()
                .orElse(null);
    }
}
