package ExoDiscover.AI.service;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class LightCurveService {

    public List<Map<String, Double>> getLightCurveData() throws IOException {

        List<Map<String, Double>> data = new ArrayList<>();

        ClassPathResource resource =
                new ClassPathResource("data/tess_lightcurve.csv");

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(
                        resource.getInputStream(),
                        StandardCharsets.UTF_8))) {

            String line;
            boolean header = true;

            while ((line = reader.readLine()) != null) {

                if (header) {
                    header = false;
                    continue;
                }

                if (line.isBlank()) {
                    continue;
                }

                String[] values = line.split(",", -1);

                if (values.length < 3) {
                    continue;
                }

                try {
                    double time = Double.parseDouble(values[0].trim());
                    double flux = Double.parseDouble(values[1].trim());
                    double error = Double.parseDouble(values[2].trim());

                    data.add(Map.of(
                            "time_days", time,
                            "normalized_flux", flux,
                            "flux_error", error
                    ));

                } catch (NumberFormatException ignored) {
                    // Skip rows containing invalid numeric values.
                }
            }
        }

        return data;
    }
}