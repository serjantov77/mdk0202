import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

class HelloHandler implements HttpHandler {
    @Override
    public void handle(HttpExchange httpExchange) throws IOException {
        String response;

        String method = httpExchange.getRequestMethod();

        switch (method) {
            case "POST":
                response = handlePostRequest(httpExchange);
                break;
            case "GET":
                response = handleGetRequest(httpExchange);
                break;

            default:
                response = "Некорректный метод!";
        }

        httpExchange.sendResponseHeaders(200, 0);
        try (OutputStream os = httpExchange.getResponseBody()) {
            os.write(response.getBytes(StandardCharsets.UTF_8));
        }
    }

    private static String handleGetRequest(HttpExchange httpExchange) {
        return "Здравствуйте!";
    }

    private static String handlePostRequest(HttpExchange httpExchange) throws IOException {
        String path = httpExchange.getRequestURI().getPath();
        String[] parts = path.split("/");
        if (parts.length != 4) {
            return "Некорректный путь!";
        }

        String profession = parts[2];
        String name = parts[3];

        InputStream input = httpExchange.getRequestBody();
        String body = new String(input.readAllBytes(), StandardCharsets.UTF_8);

        String response = body + ", " + profession + " " + name + "!";

        List<String> wishGoodDay = httpExchange.getRequestHeaders().get("X-Wish-Good-Day");

        if (wishGoodDay != null && wishGoodDay.contains("true")) {
            response += " Хорошего дня!";
        }
        return response;
    }
}
