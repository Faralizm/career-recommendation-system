import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class WebServer {
    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        
        server.createContext("/", ex -> {
            byte[] html = Files.readAllBytes(Path.of("index.html"));
            ex.getResponseHeaders().add("Content-Type", "text/html; charset=utf-8");
            ex.sendResponseHeaders(200, html.length);
            ex.getResponseBody().write(html);
            ex.close();
        });

        server.createContext("/api/recommend", ex -> {
            Map<String, String> p = new HashMap<>();
            for (String pair : ex.getRequestURI().getRawQuery().split("&")) {
                String[] kv = pair.split("=", 2);
                p.put(kv[0], URLDecoder.decode(kv[1], StandardCharsets.UTF_8));
            }

            User u = new User(p.get("name"));
            u.setProgramming(Integer.parseInt(p.get("programming")));
            u.setMathematics(Integer.parseInt(p.get("mathematics")));
            u.setProblemSolving(Integer.parseInt(p.get("problemSolving")));
            u.setAIInterest(Integer.parseInt(p.get("ai")));
            u.setCyberInterest(Integer.parseInt(p.get("cyber")));
            u.setDataInterest(Integer.parseInt(p.get("data")));
            u.setWebInterest(Integer.parseInt(p.get("web")));

            StringBuilder json = new StringBuilder("[");
            List<Career> top = new RecommendationEngine().getTop(u, 3);
            for (int i = 0; i < top.size(); i++) {
                Career c = top.get(i);
                if (i > 0) json.append(",");
                json.append(String.format(Locale.US,
                    "{\"name\":\"%s\",\"score\":%.1f,\"desc\":\"%s\"}",
                    c.getName(), c.calculateScore(u), c.getDescription()));
            }
            json.append("]");

            byte[] out = json.toString().getBytes(StandardCharsets.UTF_8);
            ex.getResponseHeaders().add("Content-Type", "application/json; charset=utf-8");
            ex.sendResponseHeaders(200, out.length);
            ex.getResponseBody().write(out);
            ex.close();
        });

        server.start();
        System.out.println("Open: http://localhost:8080");
    }
}