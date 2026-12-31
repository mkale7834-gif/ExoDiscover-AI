package ExoDiscover.AI.controller;

import ExoDiscover.AI.service.DatabricksService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class DatabricksController {

    private final DatabricksService databricksService;

    public DatabricksController(DatabricksService databricksService) {
        this.databricksService = databricksService;
    }

    @GetMapping("/api/databricks/lightcurve")
    public List<Map<String, Object>> getLightCurve() {
        return databricksService.getLightCurveData();
    }
}
