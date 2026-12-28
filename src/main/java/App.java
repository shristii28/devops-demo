import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;

public class App {
    static String page() { return "<h1>Deployed by Jenkins!</h1>"; }

    public static void main(String[] args) throws Exception {
        HttpServer s = HttpServer.create(new InetSocketAddress(8080), 0);
        s.createContext("/", e -> {
            byte[] b = page().getBytes();
            e.sendResponseHeaders(200, b.length);
            e.getResponseBody().write(b);
            e.close();
        });
        s.start();
    }
}
