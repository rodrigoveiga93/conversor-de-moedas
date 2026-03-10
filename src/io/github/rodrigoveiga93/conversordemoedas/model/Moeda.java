package io.github.rodrigoveiga93.conversordemoedas.model;

public record Moeda(String base_code,
                    String target_code,
                    double conversion_rate,
                    double conversion_result) {
}
