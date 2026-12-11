package ir.moke.git.service.gitea;

import ir.moke.git.dto.gitea.Repository;
import ir.moke.git.dto.gitea.Tag;
import ir.moke.kafir.annotation.GET;
import ir.moke.kafir.annotation.PathParameter;

import java.net.http.HttpResponse;
import java.util.List;

public interface GiteaRepository {

    @GET("/api/v1/repos/{owner}/{repo}/tags")
    HttpResponse<List<Tag>> tags(@PathParameter("owner") String owner,
                                 @PathParameter("repo") String repo);

    @GET("/api/v1/repos/{owner}/{repo}")
    HttpResponse<Repository> repository(@PathParameter("owner") String owner,
                                        @PathParameter("repo") String repo);
}
