package com.preorder.tracker.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// TODO(setup-1): Mark this class as a REST controller (@Controller + @ResponseBody: return values are
//  serialized to JSON by Jackson instead of being treated as view names).
// TODO(setup-2): Put every endpoint in this class under the "/api" prefix.
public class HealthController {

    // TODO(setup-3): Map this method to HTTP GET /api/health. Then run the app and open
    //  http://localhost:8080/api/health. You should see {"status":"UP"}.
    public Map<String, String> health() {
        return Map.of("status", "UP");
    }
}
