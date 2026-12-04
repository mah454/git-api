package ir.moke.git.service.gitea;

import ir.moke.git.dto.gitea.Organization;
import ir.moke.git.dto.gitea.Repository;
import ir.moke.kafir.annotation.GET;
import ir.moke.kafir.annotation.Header;
import ir.moke.kafir.annotation.HeaderParameter;
import ir.moke.kafir.annotation.PathParameter;

import java.net.http.HttpResponse;
import java.util.List;

@Header(parameters = @HeaderParameter(key = "Content-Type", value = "application/json"))
public interface GiteaOrganization {


    @GET("/api/v1/orgs")
    HttpResponse<List<Organization>> orgsList();

    @GET("/api/v1/orgs/{name}")
    HttpResponse<Organization> org(@PathParameter("name") String name);

    @GET("/api/v1/orgs/{name}/repos")
    HttpResponse<List<Repository>> repos(@PathParameter("name") String name);

}
