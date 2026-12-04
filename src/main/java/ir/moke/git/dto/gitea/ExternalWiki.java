package ir.moke.git.dto.gitea;

import com.fasterxml.jackson.annotation.JsonAlias;

public record ExternalWiki(@JsonAlias("external_wiki_url") String externalWikiUrl) {
}
