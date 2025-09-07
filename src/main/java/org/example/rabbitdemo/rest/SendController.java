package org.example.rabbitdemo.rest;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.example.rabbitdemo.service.MessagingService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Tag(name = "Send Messages", description = "Gửi message vào các exchange demo")
@RestController
@RequiredArgsConstructor
@RequestMapping("/send")
public class SendController {
    private final MessagingService svc;

    // ----- Direct -----
    // ví dụ: /send/direct?key=invoice.paid
    @PostMapping("/direct")
    public String sendDirect(@RequestParam String key, @RequestBody(required = false) String body) {
        svc.sendDirect(key, body != null ? body : "DIRECT:" + key);
        return "sent direct -> " + key;
    }

    // ----- Topic -----
    // ví dụ: /send/topic?key=order.created.us
    @PostMapping("/topic")
    public String sendTopic(@RequestParam String key, @RequestBody(required = false) String body) {
        svc.sendTopic(key, body != null ? body : "TOPIC:" + key);
        return "sent topic -> " + key;
    }

    // ----- Fanout -----
    // ví dụ: /send/fanout
    @PostMapping("/fanout")
    public String sendFanout(@RequestBody(required = false) String body) {
        svc.sendFanout(body != null ? body : "FANOUT broadcast");
        return "sent fanout broadcast";
    }

    // ----- Headers -----
    // ví dụ body JSON:
    // {
    //   "headers": {"format":"json","type":"report"},
    //   "message": "hello headers"
    // }
    @PostMapping("/headers")
    public String sendHeaders(@RequestBody Map<String, Object> req) {
        Map<String,Object> headers = (Map<String,Object>) req.getOrDefault("headers", Map.of());
        String message = String.valueOf(req.getOrDefault("message", "HEADERS demo"));
        svc.sendHeaders(headers, message);
        return "sent headers -> " + headers;
    }
}
