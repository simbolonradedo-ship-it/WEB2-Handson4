package com.example.springdilab.controller;

import com.example.springdilab.service.AppConfigService;
import com.example.springdilab.service.StoreInfoService;
import org.springframework.core.env.Environment;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
public class ConfigController {

    private static final String PAGE_STYLE = """
        * { box-sizing: border-box; margin: 0; padding: 0; }
        body {
            font-family: 'Segoe UI', system-ui, sans-serif;
            background: linear-gradient(135deg, #1a1a2e 0%, #16213e 50%, #0f3460 100%);
            min-height: 100vh;
            color: #e8e8e8;
            padding: 2rem;
        }
        .container { max-width: 700px; margin: 0 auto; }
        .card {
            background: rgba(255,255,255,0.06);
            border: 1px solid rgba(255,255,255,0.12);
            border-radius: 16px;
            padding: 2rem;
            margin-bottom: 1.5rem;
            box-shadow: 0 8px 32px rgba(0,0,0,0.2);
        }
        .card h1 { font-size: 1.35rem; margin-bottom: 0.5rem; color: #fff; font-weight: 600; }
        .card .sub { color: #a0a0a0; font-size: 0.9rem; margin-bottom: 1.25rem; }
        table { width: 100%; border-collapse: collapse; }
        th, td { padding: 0.75rem 1rem; text-align: left; border-bottom: 1px solid rgba(255,255,255,0.08); }
        th { color: #a0a0a0; font-weight: 600; font-size: 0.9rem; width: 40%; }
        td { color: #a8e6cf; }
        tr:last-child td, tr:last-child th { border-bottom: none; }
        .back {
            display: inline-flex; align-items: center; gap: 0.35rem;
            margin-top: 1.25rem; padding: 0.5rem 0;
            color: #e94560; text-decoration: none; font-size: 0.95rem;
            transition: color 0.2s;
        }
        .back:hover { color: #ff6b6b; }
        .badge { display: inline-block; padding: 0.2rem 0.5rem; background: rgba(233,69,96,0.25); border-radius: 6px; font-size: 0.85rem; color: #ff9f9f; }
        """;

    private final AppConfigService configService;
    private final StoreInfoService storeInfoService;
    private final Environment environment;

    public ConfigController(AppConfigService configService,
                            StoreInfoService storeInfoService,
                            Environment environment) {
        this.configService = configService;
        this.storeInfoService = storeInfoService;
        this.environment = environment;
    }

    @GetMapping(value = "/config", produces = MediaType.TEXT_HTML_VALUE)
    public String showConfigHtml() {
        Map<String, Object> config = new LinkedHashMap<>();
        String[] profiles = environment.getActiveProfiles();
        config.put("Active Profile", profiles.length == 0 ? "(default)" : String.join(", ", profiles));
        config.put("Info Aplikasi", configService.getAppInfo());
        config.put("Nama Default", configService.getDefaultName());
        config.put("Prefix Greeting", configService.getGreetingPrefix());
        config.put("Max Retry", configService.getMaxRetry());
        config.put("Dark Mode", configService.isDarkModeEnabled());
        config.put("Admin Email", configService.getAdminEmail());

        String rows = config.entrySet().stream()
                .map(e -> "<tr><th>%s</th><td>%s</td></tr>"
                        .formatted(escapeHtml(e.getKey()), escapeHtml(String.valueOf(e.getValue()))))
                .collect(Collectors.joining());

        return """
            <!DOCTYPE html>
            <html lang="id">
            <head>
                <meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <title>Config - Spring DI Lab</title>
                <style>%s</style>
            </head>
            <body>
                <div class="container">
                    <div class="card">
                        <h1>Konfigurasi Aplikasi</h1>
                        <p class="sub">Profile &amp; pengaturan dari application.properties</p>
                        <table><tbody>%s</tbody></table>
                        <a class="back" href="/">← Kembali ke Home</a>
                    </div>
                </div>
            </body>
            </html>
            """.formatted(PAGE_STYLE, rows);
    }

    @GetMapping(value = "/store", produces = MediaType.TEXT_HTML_VALUE)
    public String showStoreHtml() {
        Map<String, String> info = storeInfoService.getStoreInfo();
        String rows = info.entrySet().stream()
                .map(e -> "<tr><th>%s</th><td>%s</td></tr>"
                        .formatted(escapeHtml(label(e.getKey())), escapeHtml(e.getValue())))
                .collect(Collectors.joining());

        return """
            <!DOCTYPE html>
            <html lang="id">
            <head>
                <meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <title>Store - Spring DI Lab</title>
                <style>%s</style>
            </head>
            <body>
                <div class="container">
                    <div class="card">
                        <h1>Informasi Toko</h1>
                        <p class="sub">Jam operasional &amp; data toko</p>
                        <table><tbody>%s</tbody></table>
                        <a class="back" href="/">← Kembali ke Home</a>
                    </div>
                </div>
            </body>
            </html>
            """.formatted(PAGE_STYLE, rows);
    }

    private static String label(String key) {
        return switch (key) {
            case "name" -> "Nama Toko";
            case "openHour" -> "Jam Buka";
            case "closeHour" -> "Jam Tutup";
            default -> key;
        };
    }

    private static String escapeHtml(String s) {
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }
}
