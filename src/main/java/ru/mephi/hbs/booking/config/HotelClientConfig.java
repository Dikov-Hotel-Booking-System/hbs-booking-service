package ru.mephi.hbs.booking.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;
import org.springframework.cloud.client.loadbalancer.LoadBalancerInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.util.Assert;
import org.springframework.web.client.RestClient;

import java.net.http.HttpClient;
import java.time.Duration;

import static java.nio.charset.StandardCharsets.UTF_8;

@Configuration
public class HotelClientConfig {

    private static final String HOTEL_SERVICE_URL = "http://hbs-hotel-service";
    private static final String BOOKING_SERVICE = "hbs-booking-service";
    private static final Duration CONNECT_TIMEOUT = Duration.ofSeconds(3);
    private static final Duration READ_TIMEOUT = Duration.ofSeconds(5);

    @Bean
    RestClient hotelRestClient(
            LoadBalancerClient loadBalancerClient,
            @Value("${hbs.interservice.password:}") String password
    ) {
        HttpClient httpClient = HttpClient.newBuilder()
                .connectTimeout(CONNECT_TIMEOUT)
                .build();
        JdkClientHttpRequestFactory requestFactory = new JdkClientHttpRequestFactory(httpClient);
        requestFactory.setReadTimeout(READ_TIMEOUT);

        RestClient.Builder builder = RestClient.builder()
                .requestFactory(requestFactory)
                .baseUrl(HOTEL_SERVICE_URL)
                .requestInterceptor(new LoadBalancerInterceptor(loadBalancerClient));

        return buildAuthenticatedClient(builder, password);
    }

    RestClient buildAuthenticatedClient(RestClient.Builder builder, String password) {
        return builder.defaultRequest(request -> {
                    Assert.state(!password.isBlank(), "Configure hbs.interservice.password for Hotel Service calls");
                    request.headers(headers -> headers.setBasicAuth(BOOKING_SERVICE, password, UTF_8));
                })
                .build();
    }

}
