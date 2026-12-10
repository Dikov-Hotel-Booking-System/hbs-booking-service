package ru.mephi.hbs.booking.config;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpHeaders;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.web.client.RestClient;
import ru.mephi.hbs.booking.client.ReleaseRoomClient;
import ru.mephi.hbs.booking.model.client.request.ReleaseRoomClientRequest;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.net.URI;
import java.time.LocalDate;

import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.http.HttpMethod.POST;
import static org.springframework.http.HttpStatus.NO_CONTENT;
import static org.springframework.http.MediaType.APPLICATION_JSON;

class HotelClientConfigTest {

    private static final String HOTEL_URL = "http://hbs-hotel-service";
    private static final String BOOKING_SERVICE = "hbs-booking-service";
    private static final String PASSWORD = "password";
    private static final long ROOM_ID = 1L;
    private static final long BOOKING_ID = 2L;
    private static final LocalDate START_DATE = LocalDate.of(2026, 12, 21);
    private static final LocalDate END_DATE = START_DATE.plusDays(1);

    @Test
    void sendsReleaseRequestWithServiceCredentials() throws IOException {
        ClientHttpResponse response = mock(ClientHttpResponse.class);
        when(response.getStatusCode()).thenReturn(NO_CONTENT);
        when(response.getHeaders()).thenReturn(HttpHeaders.EMPTY);
        JsonMapper mapper = JsonMapper.builder().build();
        String encodedCredentials = HttpHeaders.encodeBasicAuth(BOOKING_SERVICE, PASSWORD, UTF_8);
        RestClient.Builder builder = RestClient.builder()
                .baseUrl(HOTEL_URL)
                .requestInterceptor((request, body, execution) -> {
                    assertEquals(POST, request.getMethod());
                    assertEquals(URI.create(HOTEL_URL + "/api/rooms/" + ROOM_ID + "/release"), request.getURI());
                    assertEquals("Basic " + encodedCredentials, request.getHeaders().getFirst(HttpHeaders.AUTHORIZATION));
                    assertEquals(APPLICATION_JSON, request.getHeaders().getContentType());

                    JsonNode payload = mapper.readTree(body);
                    assertEquals(BOOKING_ID, payload.get("booking_id").longValue());
                    assertEquals(START_DATE.toString(), payload.get("start_date").asString());
                    assertEquals(END_DATE.toString(), payload.get("end_date").asString());

                    return response;
                });
        ReleaseRoomClient client = new ReleaseRoomClient(new HotelClientConfig().buildAuthenticatedClient(builder, PASSWORD));

        client.releaseRoom(ROOM_ID, releaseRequest());
    }

    @Test
    void rejectsCallsWithoutServicePassword() {
        RestClient.Builder builder = RestClient.builder().baseUrl(HOTEL_URL);
        ReleaseRoomClient client = new ReleaseRoomClient(new HotelClientConfig().buildAuthenticatedClient(builder, ""));

        assertThrows(IllegalStateException.class, () -> client.releaseRoom(ROOM_ID, releaseRequest()));
    }

    private ReleaseRoomClientRequest releaseRequest() {
        return ReleaseRoomClientRequest.builder()
                .bookingId(BOOKING_ID)
                .startDate(START_DATE)
                .endDate(END_DATE)
                .build();
    }

}
