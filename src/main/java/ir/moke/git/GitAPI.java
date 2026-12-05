package ir.moke.git;

import ir.moke.kafir.http.Kafir;

import javax.net.ssl.SSLContext;
import java.net.Authenticator;
import java.net.http.HttpClient;
import java.util.Map;

public class GitAPI {
    private static final String baseURL = "http://%s:%s";

    private final String host;
    private final int port;
    private final SSLContext sslContext;
    private Authenticator authenticator;

    public GitAPI(String host, int port) {
        this.host = host;
        this.port = port;
        this.sslContext = null;
    }

    public GitAPI(String host, int port, Authenticator authenticator) {
        this.host = host;
        this.port = port;
        this.sslContext = null;
        this.authenticator = authenticator;
    }

    public GitAPI(String host, int port, SSLContext sslContext) {
        this.host = host;
        this.port = port;
        this.sslContext = sslContext;
    }

    public <T> T api(Class<T> clazz) {
        Kafir.KafirBuilder kafirBuilder = new Kafir.KafirBuilder()
                .setBaseUri(baseURL.formatted(host, port))
                .setSslContext(sslContext)
                .setAuthenticator(authenticator)
                .setHeaders(Map.of("Content-Type", "application/json"))
                .setVersion(HttpClient.Version.HTTP_2);

        return kafirBuilder.build(clazz);
    }
}
