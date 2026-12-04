package ir.moke.git.dto.gitea;

import java.time.ZonedDateTime;

public record CommitMeta(ZonedDateTime created,
                         String sha,
                         String url) {
}
