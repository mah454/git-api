package ir.moke.git.service.gitea;

import ir.moke.git.GitAPI;
import ir.moke.git.dto.gitea.Organization;
import ir.moke.git.dto.gitea.Repository;
import ir.moke.utils.JsonUtils;
import org.junit.jupiter.api.*;

import java.net.http.HttpResponse;
import java.util.List;
import java.util.Map;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class GiteaOrganizationTest {
    private static final GitAPI git = new GitAPI("127.0.0.1", 3000, Map.of("Authorization", "token c75bce91e03f2523f763d7e650f42d91c962a9f7"));
    private static final GiteaOrganization gitea = git.api(GiteaOrganization.class);

    private static String organization_name;

    @Test
    @Order(0)
    void orgsList() throws Exception {
        HttpResponse<List<Organization>> response = gitea.orgsList();
        organization_name = response.body().getFirst().name();
        Assertions.assertEquals(200, response.statusCode());
    }

    @Test
    @Order(1)
    void org() throws Exception {
        HttpResponse<Organization> response = gitea.org(organization_name);
        System.out.println(response.body());
        Assertions.assertEquals(200, response.statusCode());
    }

    @Test
    @Order(2)
    void repos() throws Exception {
        HttpResponse<List<Repository>> response = gitea.repos(organization_name);
        System.out.println(response.body());
        System.out.println(JsonUtils.toJson(response.body()));
        Assertions.assertEquals(200, response.statusCode());
    }

    @Test
    @Order(3)
    void userOrgs() throws Exception {
        HttpResponse<List<Organization>> response = gitea.userOrgs();
        System.out.println(response.body());
        System.out.println(JsonUtils.toJson(response.body()));
        Assertions.assertEquals(200, response.statusCode());
    }
}
