import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class HttpHeadersTask {
    public static void main(String[] args) throws IOException, InterruptedException {
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://httpbin.org/headers"))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println("Response status code: " + response.statusCode());
        System.out.println("Response body: " + response.body());

        String body = response.body();

        String headersPart = body.replaceAll(".*\"headers\"\\s*:\\s*\\{(.*)\\}.*", "$1");

        String values = headersPart.replaceAll("\"[^\"]+\"\\s*:\\s*\"([^\"]+)\"", "$1")
                .replaceAll("\\s*,\\s*", ", ");

        System.out.println("Header values: " + values);
    }
}
