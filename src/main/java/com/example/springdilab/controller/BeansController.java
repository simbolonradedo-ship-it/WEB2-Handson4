package com.example.springdilab.controller;

import org.springframework.context.ApplicationContext;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class BeansController {

    private static final String BASE_STYLE = """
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
        .card h1 { font-size: 1.35rem; margin-bottom: 0.5rem; color: #fff; }
        .count { color: #a0a0a0; font-size: 0.9rem; margin-bottom: 1rem; }
        table { width: 100%; border-collapse: collapse; }
        th, td { padding: 0.75rem 1rem; text-align: left; border-bottom: 1px solid rgba(255,255,255,0.08); }
        th { color: #a0a0a0; font-weight: 600; font-size: 0.9rem; }
        tr:last-child td, tr:last-child th { border-bottom: none; }
        td.bean-name { color: #ffd93d; font-family: monospace; }
        td.bean-type { color: #a8e6cf; font-family: monospace; font-size: 0.9rem; }
        .back { display: inline-flex; align-items: center; margin-top: 1.25rem; color: #e94560; text-decoration: none; font-size: 0.95rem; transition: color 0.2s; }
        .back:hover { color: #ff6b6b; }
        """;

    private final ApplicationContext applicationContext;

    public BeansController(ApplicationContext applicationContext) {
        this.applicationContext = applicationContext;
    }

    @GetMapping(value = "/beans", produces = MediaType.TEXT_HTML_VALUE)
    public String showBeans() {
        String[] beanNames = applicationContext.getBeanDefinitionNames();
        List<String> rows = new ArrayList<>();
        for (String name : beanNames) {
            Object bean = applicationContext.getBean(name);
            String packageName = bean.getClass().getPackageName();
            if (packageName.startsWith("com.example")) {
                String typeDisplay = formatBeanType(bean);
                rows.add("<tr><td class=\"bean-name\">%s</td><td class=\"bean-type\">%s</td></tr>"
                        .formatted(escapeHtml(name), escapeHtml(typeDisplay)));
            }
        }

        String tableBody = rows.stream().collect(Collectors.joining());
        String count = "Total: %d bean(s) dari package com.example".formatted(rows.size());

        return """
            <!DOCTYPE html>
            <html lang="id">
            <head>
                <meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <title>Beans - Spring DI Lab</title>
                <style>%s</style>
            </head>
            <body>
                <div class="container">
                    <div class="card">
                        <h1>Bean yang terdaftar di ApplicationContext</h1>
                        <p class="count">%s</p>
                        <table>
                            <thead><tr><th>Bean name</th><th>Class / type</th></tr></thead>
                            <tbody>%s</tbody>
                        </table>
                        <a class="back" href="/">← Kembali ke Home</a>
                    </div>
                </div>
            </body>
            </html>
            """.formatted(BASE_STYLE, count, tableBody);
    }

    private static String formatBeanType(Object bean) {
        Class<?> clazz = bean.getClass();
        String name = clazz.getName();
        if (name.contains("$$SpringCGLIB$$")) {
            String base = name.substring(0, name.indexOf("$$"));
            String simple = base.contains(".") ? base.substring(base.lastIndexOf('.') + 1) : base;
            return simple + " (proxy)";
        }
        if (name.contains("$$Lambda")) {
            String base = name.substring(0, name.indexOf("$$"));
            String simple = base.contains(".") ? base.substring(base.lastIndexOf('.') + 1) : base;
            return simple + " (lambda)";
        }
        return clazz.getSimpleName();
    }

    private static String escapeHtml(String s) {
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }
}
