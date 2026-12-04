package ir.moke.git.dto.gitea;

import com.fasterxml.jackson.annotation.JsonAlias;

public record Organization(@JsonAlias("avatar_url") String avatarUrl,
                           String description,
                           String email,
                           @JsonAlias("full_name") String fullName,
                           Integer id,
                           String location,
                           String name,
                           @JsonAlias("repo_admin_change_team_access") Boolean repoAdminChangeTeamAccess,
                           String username,
                           Visibility visibility,
                           String website) {
}
