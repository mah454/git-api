package ir.moke.git.service.gitea;

import com.fasterxml.jackson.core.JsonProcessingException;
import ir.moke.git.GitAPI;
import ir.moke.git.dto.gitea.Organization;
import ir.moke.git.dto.gitea.Repository;
import ir.moke.git.dto.gitea.Tag;
import ir.moke.utils.JsonUtils;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.net.http.HttpResponse;
import java.util.List;

class GiteaRepositoryTest {
    private static final GitAPI git = new GitAPI("127.0.0.1", 3000);
    private static final GiteaRepository giteaRepo = git.api(GiteaRepository.class);
    private static final GiteaOrganization giteaOrganization = git.api(GiteaOrganization.class);
    private static String owner ;
    private static String repo ;

    @BeforeAll
    public static void init() {
        Organization organization = giteaOrganization.orgsList().body().getFirst();
        owner = organization.name();

        Repository repository = giteaOrganization.repos(owner).body().getFirst();
        repo = repository.name();
    }

    @Test
    void tags() throws JsonProcessingException {
        HttpResponse<List<Tag>> response = giteaRepo.tags(owner,repo);
        System.out.println(JsonUtils.toJson(response.body()));
    }

    @Test
    void repository() throws JsonProcessingException {
        HttpResponse<Repository> response = giteaRepo.repository(owner,repo);
        System.out.println(JsonUtils.toJson(response.body()));
    }
}