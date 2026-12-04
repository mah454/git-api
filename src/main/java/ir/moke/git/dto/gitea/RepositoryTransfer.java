package ir.moke.git.dto.gitea;

import java.util.List;

public record RepositoryTransfer(User doer,
                                 User recipient,
                                 List<Team> teams) {
}
