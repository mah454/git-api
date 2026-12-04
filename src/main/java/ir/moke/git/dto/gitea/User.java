package ir.moke.git.dto.gitea;

import java.time.ZonedDateTime;

public record User(Boolean active,
                   String avatar_url,
                   ZonedDateTime created,
                   String description,
                   String email,
                   Long followers_count,
                   Long following_count,
                   String full_name,
                   String html_url,
                   Long id,
                   Boolean is_admin,
                   String language,
                   ZonedDateTime last_login,
                   String location,
                   String login,
                   String login_name,
                   Boolean prohibit_login,
                   Boolean restricted,
                   Long source_id,
                   Long starred_repos_count,
                   String type,
                   String visibility,
                   String website) {
}
