package ir.moke.git.dto.gitea;

import com.fasterxml.jackson.annotation.JsonAlias;

public record InternalTracker(
        @JsonAlias("allow_only_contributors_to_track_time") Boolean allowOnlyContributorsToTrackTime,
        @JsonAlias("enable_issue_dependencies") Boolean enableIssueDependencies,
        @JsonAlias("external_tracker_style") String externalTrackerStyle,
        @JsonAlias("enable_time_tracker") Boolean enableTimeTracker) {
}
