
package ExoDiscover.AI.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class HealthController {

    @GetMapping("/api/health")
    public Map<String, String> health() {
        return Map.of(
                "project", "ExoDiscover AI",
                "status", "Running",
                "message", "Exoplanet discovery backend is ready!"
        );
    }

    @GetMapping("/api/analysis/summary")
    public Map<String, Object> analysisSummary() {
        return Map.of(
                "target", "TIC 261136679 (Pi Mensae)",
                "method", "Box Least Squares (BLS)",
                "periodDays", 6.2672,
                "transitDurationDays", 0.116,
                "blsPower", 6.725058654428011e-06,
                "result", "Preliminary transit-like signal",
                "validation", "Further scientific validation required"
        );
    }
}
