package io.github.rodrigoveiga93.conversordemoedas.service;

import com.google.gson.Gson;
import io.github.rodrigoveiga93.conversordemoedas.model.Moeda;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaMoeda {

    private static final String API_KEY = System.getenv("EXCHANGERATE_API_KEY");

    public Moeda realizarConversao(String moedaBase, String moedaAlvo, double valor) {
        String url = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/pair/" + moedaBase + "/" + moedaAlvo + "/" + valor;

        URI endereco = URI.create(url);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(endereco)
                .build();

        try {
            HttpResponse<String> response = HttpClient
                    .newHttpClient()
                    .send(request, HttpResponse.BodyHandlers.ofString());

            // O Gson faz a mágica de pegar o JSON e transformar direto no Record Moeda!
            return new Gson().fromJson(response.body(), Moeda.class);

        } catch (Exception e) {
            throw new RuntimeException("Não foi possível realizar a conversão da moeda. Verifique a conexão ou a API Key.");
        }
    }
}
