package ir.moke.git.dto.gitea;

import com.fasterxml.jackson.annotation.JsonAlias;

import java.util.List;

public record Team(@JsonAlias("can_create_org_repo") Boolean canCreateOrgRepo,
                   String description,
                   Long id,
                   @JsonAlias("includes_all_repositories") Boolean includesAllRepositories,
                   String name,
                   Organization organization,
                   AccessLevelName permission,
                   List<String> units,
                   @JsonAlias("units_map") UnitMap unitsMap,
                   Visibility visibility) {
}
