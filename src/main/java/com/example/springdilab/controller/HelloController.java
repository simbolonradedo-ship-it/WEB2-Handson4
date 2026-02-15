package com.example.springdilab.controller;

import com.example.springdilab.service.GreetingService;
import com.example.springdilab.service.OrderService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private static final String PAGE_STYLE = """
        * { box-sizing: border-box; margin: 0; padding: 0; }
        body {
            font-family: 'Segoe UI', system-ui, sans-serif;
            background: linear-gradient(135deg, #1a1a2e 0%, #16213e 50%, #0f3460 100%);
            min-height: 100vh;
            color: #e8e8e8;
            padding: 2rem;
        }
        .container { max-width: 600px; margin: 0 auto; }
        .card {
            background: rgba(255,255,255,0.06);
            border: 1px solid rgba(255,255,255,0.12);
            border-radius: 16px;
            padding: 2rem;
            margin-bottom: 1.5rem;
            box-shadow: 0 8px 32px rgba(0,0,0,0.2);
        }
        .card h1 { font-size: 1.25rem; margin-bottom: 1rem; color: #a0a0a0; font-weight: 600; }
        .card .result { font-size: 1.35rem; color: #a8e6cf; line-height: 1.6; }
        .back {
            display: inline-flex; align-items: center; gap: 0.35rem;
            margin-top: 1.25rem; padding: 0.5rem 0;
            color: #e94560; text-decoration: none; font-size: 0.95rem;
            transition: color 0.2s;
        }
        .back:hover { color: #ff6b6b; }
        """;

    private final GreetingService greetingService;
    private final OrderService orderService;

    public HelloController(GreetingService greetingService,
                           OrderService orderService) {
        this.greetingService = greetingService;
        this.orderService = orderService;
    }

    @GetMapping(value = "/hello", produces = MediaType.TEXT_HTML_VALUE)
    public String hello(@RequestParam(defaultValue = "Mahasiswa") String name) {
        String message = greetingService.greet(name);
        return """
            <!DOCTYPE html>
            <html lang="id">
            <head>
                <meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <title>Hello - Spring DI Lab</title>
                <style>%s</style>
            </head>
            <body>
                <div class="container">
                    <div class="card">
                        <h1>Greeting</h1>
                        <p class="result">%s</p>
                        <a class="back" href="/">← Kembali ke Home</a>
                    </div>
                </div>
            </body>
            </html>
            """.formatted(PAGE_STYLE, escapeHtml(message));
    }

    @GetMapping(value = "/order", produces = MediaType.TEXT_HTML_VALUE)
    public String order(@RequestParam(defaultValue = "john@example.com") String email,
                        @RequestParam(defaultValue = "Nasi Goreng") String item) {
        String result = orderService.placeOrder(email, item);
        return """
            <!DOCTYPE html>
            <html lang="id">
            <head>
                <meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <title>Order - Spring DI Lab</title>
                <style>%s</style>
            </head>
            <body>
                <div class="container">
                    <div class="card">
                        <h1>Hasil Pesanan</h1>
                        <p class="result">%s</p>
                        <a class="back" href="/">← Kembali ke Home</a>
                    </div>
                </div>
            </body>
            </html>
            """.formatted(PAGE_STYLE, escapeHtml(result));
    }

    private static String escapeHtml(String s) {
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }
}
