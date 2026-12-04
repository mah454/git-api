package ir.moke.git.dto.gitea;

import com.fasterxml.jackson.annotation.JsonAlias;

public record ExternalTracker(@JsonAlias("external_tracker_format") String externalTrackerFormat,
                              @JsonAlias("external_tracker_regexp_pattern") String externalTrackerRegexpPattern,
                              @JsonAlias("external_tracker_style") String externalTrackerStyle,
                              @JsonAlias("external_tracker_url") String externalTrackerUrl) {
}
