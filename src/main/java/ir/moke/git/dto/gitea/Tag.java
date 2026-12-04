package ir.moke.git.dto.gitea;

public record Tag(CommitMeta commit,
                  String id,
                  String message,
                  String name,
                  String tarball_url,
                  String zipball_url) {
}
