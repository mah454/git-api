package ir.moke.git;

import ir.moke.kafir.http.Kafir;

import javax.net.ssl.SSLContext;
import java.net.Authenticator;
import java.net.http.HttpClient;
import java.util.HashMap;
import java.util.Map;

public class GitAPI {
    private static final String baseURL = "http://%s:%s";

    private final String host;
    private final int port;
    private final SSLContext sslContext;
    private Authenticator authenticator;
    private final Map<String, String> headers = new HashMap<>();

    public GitAPI(String host, int port) {
        this.host = host;
        this.port = port;
        this.sslContext = null;
    }

    public GitAPI(String host, int port, Map<String, String> headers) {
        this.host = host;
        this.port = port;
        this.sslContext = null;
        this.headers.putAll(headers);
    }

    public GitAPI(String host, int port, Authenticator authenticator) {
        this.host = host;
        this.port = port;
        this.sslContext = null;
        this.authenticator = authenticator;
    }

    public GitAPI(String host, int port, Map<String, String> headers, Authenticator authenticator) {
        this.host = host;
        this.port = port;
        this.sslContext = null;
        this.headers.putAll(headers);
        this.authenticator = authenticator;
    }

    public GitAPI(String host, int port, SSLContext sslContext) {
        this.host = host;
        this.port = port;
        this.sslContext = sslContext;
    }

    public <T> T api(Class<T> clazz) {
        headers.put("Content-Type", "application/json");
        Kafir.KafirBuilder kafirBuilder = new Kafir.KafirBuilder()
                .setBaseUri(baseURL.formatted(host, port))
                .setSslContext(sslContext)
                .setHeaders(headers)
                .setAuthenticator(authenticator)
                .setVersion(HttpClient.Version.HTTP_2);

        return kafirBuilder.build(clazz);
    }
}
