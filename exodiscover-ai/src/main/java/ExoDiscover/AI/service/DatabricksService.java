
package ExoDiscover.AI.service;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class DatabricksService {

    private final RestClient client;
    private final String warehouseId;

    public DatabricksService() {

        String host = System.getenv("DATABRICKS_HOST");
        String token = System.getenv("DATABRICKS_TOKEN");

        // Support both warehouse variable names
        String warehouse = System.getenv("DATABRICKS_SQL_WAREHOUSE_ID");

        if (warehouse == null || warehouse.isBlank()) {
            warehouse = System.getenv("DATABRICKS_WAREHOUSE_ID");
        }

        if (host == null || host.isBlank()
                || token == null || token.isBlank()
                || warehouse == null || warehouse.isBlank()) {

            throw new IllegalStateException(
                    "Databricks configuration missing. Check HOST, TOKEN and WAREHOUSE_ID."
            );
        }

        host = host.trim().replaceAll("/+$", "");
        token = token.trim();
        this.warehouseId = warehouse.trim();

        this.client = RestClient.builder()
                .baseUrl(host)
                .defaultHeader("Authorization", "Bearer " + token)
                .defaultHeader("Content-Type", "application/json")
                .build();
    }

    public List<Map<String, Object>> getLightCurveData() {

        Map<String, Object> request = Map.of(
                "warehouse_id", warehouseId,
                "statement",
                "SELECT time_days, normalized_flux, flux_error " +
                        "FROM workspace.default.exodiscover_tess_real " +
                        "ORDER BY time_days",
                "wait_timeout", "30s",
                "on_wait_timeout", "CONTINUE",
                "format", "JSON_ARRAY",
                "disposition", "INLINE",
                "row_limit", 20000
        );

        JsonNode result = client.post()
                .uri("/api/2.0/sql/statements")
                .body(request)
                .retrieve()
                .body(JsonNode.class);

        if (result == null) {
            throw new IllegalStateException(
                    "No response from Databricks."
            );
        }

        String statementId = result.path("statement_id").asText();

        if (statementId.isBlank()) {
            throw new IllegalStateException(
                    "Databricks did not return a statement ID: " + result
            );
        }

        String state = result.path("status").path("state").asText();

        int attempts = 0;

        while ("RUNNING".equals(state) || "PENDING".equals(state)) {

            if (++attempts > 60) {
                throw new IllegalStateException(
                        "Databricks query is taking too long."
                );
            }

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(
                        "Query interrupted.", e
                );
            }

            result = client.get()
                    .uri("/api/2.0/sql/statements/{id}", statementId)
                    .retrieve()
                    .body(JsonNode.class);

            if (result == null) {
                throw new IllegalStateException(
                        "Could not retrieve Databricks query status."
                );
            }

            state = result.path("status").path("state").asText();
        }

        if (!"SUCCEEDED".equals(state)) {
            throw new IllegalStateException(
                    "Databricks query failed: " + result.path("status")
            );
        }

        JsonNode columns = result.path("manifest")
                .path("schema")
                .path("columns");

        JsonNode rows = result.path("result")
                .path("data_array");

        if (!columns.isArray() || !rows.isArray()) {
            throw new IllegalStateException(
                    "Databricks returned an unexpected result format."
            );
        }

        List<String> columnNames = new ArrayList<>();

        for (JsonNode column : columns) {
            columnNames.add(column.path("name").asText());
        }

        List<Map<String, Object>> observations = new ArrayList<>();

        for (JsonNode row : rows) {

            Map<String, Object> observation = new LinkedHashMap<>();

            for (int i = 0; i < columnNames.size(); i++) {

                JsonNode value = row.get(i);

                observation.put(
                        columnNames.get(i),
                        value == null || value.isNull()
                                ? null
                                : value.asDouble()
                );
            }

            observations.add(observation);
        }

        return observations;
    }
}
