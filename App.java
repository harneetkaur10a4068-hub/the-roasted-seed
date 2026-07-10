import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;

import java.io.OutputStream;
import java.net.InetSocketAddress;

public class App {

    public static void main(String[] args) throws Exception {

    HttpServer server = HttpServer.create(new InetSocketAddress(12346), 0);

        server.createContext("/order", (HttpExchange exchange) -> {
            System.out.println("Received a brand new coffee order request!");
            
            // 🌟 THIS IS THE CORS HEADER TO ALLOW THE BROWSER CONNECTION
            exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
            exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "POST, GET, OPTIONS");
            exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");

            // Handle preflight OPTIONS requests from Chrome
            if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(204, -1);
                return;
            }

            String response = "Your Coffee Order has been Placed Successfully!";
            byte[] responseBytes = response.getBytes();
            exchange.sendResponseHeaders(200, responseBytes.length);
            
            OutputStream os = exchange.getResponseBody();
            os.write(responseBytes);
            os.close();
        });

        server.start();

        System.out.println("Server Running at http://localhost:12346/order");
    }
}
