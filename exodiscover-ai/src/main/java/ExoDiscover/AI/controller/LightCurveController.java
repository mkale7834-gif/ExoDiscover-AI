package ExoDiscover.AI.controller;

import ExoDiscover.AI.service.LightCurveService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
public class LightCurveController {

    private final LightCurveService lightCurveService;

    public LightCurveController(LightCurveService lightCurveService) {
        this.lightCurveService = lightCurveService;
    }

    @GetMapping("/api/analysis/lightcurve")
    public List<Map<String, Double>> getLightCurve() throws IOException {
        return lightCurveService.getLightCurveData();
    }
}