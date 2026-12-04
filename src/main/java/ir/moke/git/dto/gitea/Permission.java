package ir.moke.git.dto.gitea;

public record Permission(Boolean admin,
                         Boolean pool,
                         Boolean push) {
}
