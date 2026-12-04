package ir.moke.git.service.gitea;

import ir.moke.git.dto.gitea.Tag;
import ir.moke.kafir.annotation.GET;
import ir.moke.kafir.annotation.Header;
import ir.moke.kafir.annotation.HeaderParameter;
import ir.moke.kafir.annotation.PathParameter;

import java.net.http.HttpResponse;
import java.util.List;

@Header(parameters = @HeaderParameter(key = "Content-Type", value = "application/json"))
public interface GiteaRepository {

    @GET("/api/v1/repos/{owner}/{repo}/tags")
    HttpResponse<List<Tag>> tags(@PathParameter("owner") String owner,
                                 @PathParameter("repo") String repo);
}
