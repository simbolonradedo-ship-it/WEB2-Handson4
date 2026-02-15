package com.example.springdilab.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping(value = "/", produces = MediaType.TEXT_HTML_VALUE)
    public String home() {
        return """
            <!DOCTYPE html>
            <html lang="id">
            <head>
                <meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <title>Spring DI Lab - Home</title>
                <style>
                    * { box-sizing: border-box; margin: 0; padding: 0; }
                    body {
                        font-family: 'Segoe UI', system-ui, sans-serif;
                        background: linear-gradient(135deg, #1a1a2e 0%, #16213e 50%, #0f3460 100%);
                        min-height: 100vh;
                        color: #e8e8e8;
                        padding: 2rem;
                    }
                    .container { max-width: 900px; margin: 0 auto; }
                    h1 {
                        font-size: 2rem;
                        margin-bottom: 0.5rem;
                        background: linear-gradient(90deg, #e94560, #ff6b6b);
                        -webkit-background-clip: text;
                        -webkit-text-fill-color: transparent;
                        background-clip: text;
                    }
                    .subtitle { color: #a0a0a0; margin-bottom: 2rem; font-size: 1rem; }
                    .nav-grid {
                        display: grid;
                        grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
                        gap: 1rem;
                    }
                    .nav-card {
                        display: block;
                        padding: 1.35rem 1.5rem;
                        background: rgba(255,255,255,0.06);
                        border: 1px solid rgba(255,255,255,0.12);
                        border-radius: 16px;
                        color: #e8e8e8;
                        text-decoration: none;
                        transition: transform 0.2s, background 0.2s, box-shadow 0.2s;
                        box-shadow: 0 4px 20px rgba(0,0,0,0.15);
                    }
                    .nav-card:hover {
                        background: rgba(233, 69, 96, 0.18);
                        border-color: #e94560;
                        transform: translateY(-3px);
                        box-shadow: 0 8px 28px rgba(233, 69, 96, 0.2);
                    }
                    .nav-card strong { display: block; margin-bottom: 0.25rem; color: #fff; }
                    .nav-card span { font-size: 0.9rem; color: #a0a0a0; }
                    footer { margin-top: 2.5rem; text-align: center; color: #666; font-size: 0.85rem; }
                </style>
            </head>
            <body>
                <div class="container">
                    <h1>Spring DI Lab</h1>
                    <p class="subtitle">Aplikasi latihan Week 3 — IoC, DI & Configuration</p>
                    <div class="nav-grid">
                        <a class="nav-card" href="/beans"><strong>Beans</strong><span>Daftar Bean di ApplicationContext</span></a>
                        <a class="nav-card" href="/hello"><strong>Hello</strong><span>Greeting dengan nama</span></a>
                        <a class="nav-card" href="/order"><strong>Order</strong><span>Pesan & notifikasi</span></a>
                        <a class="nav-card" href="/config"><strong>Config</strong><span>Konfigurasi & profile</span></a>
                        <a class="nav-card" href="/store"><strong>Store</strong><span>Info toko & jam buka</span></a>
                    </div>
                    <footer>WEB-202 Spring Boot Full-Stack · Week 3</footer>
                </div>
            </body>
            </html>
            """;
    }
}
