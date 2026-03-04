package com.github.AdylovMurad;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Task4 implements Runnable {

    @Override
    public void run() {
        try {
            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://httpbin.org/ip"))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                System.out.println("Ошибка HTTP: " + response.statusCode());
                return;
            }

            ObjectMapper mapper = new ObjectMapper();
            IpResponse ipResponse = mapper.readValue(response.body(), IpResponse.class);

            System.out.println("Ваш IP-адрес: " + ipResponse.getOrigin());

        } catch (Exception e) {
            System.out.println("Ошибка при выполнении запроса: " + e.getMessage());
            e.printStackTrace();
        }
    }
}