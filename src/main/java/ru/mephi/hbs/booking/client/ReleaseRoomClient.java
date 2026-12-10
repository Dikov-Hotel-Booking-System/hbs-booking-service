package ru.mephi.hbs.booking.client;

import jakarta.annotation.Nonnull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import ru.mephi.hbs.booking.model.client.request.ReleaseRoomClientRequest;

import static lombok.AccessLevel.PRIVATE;
import static org.springframework.http.MediaType.APPLICATION_JSON;

@Component
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class ReleaseRoomClient {

    private static final String RELEASE_ROOM = "/api/rooms/{id}/release";

    RestClient hotelRestClient;

    public void releaseRoom(long roomId, @Nonnull ReleaseRoomClientRequest request) {
        hotelRestClient.post()
                .uri(RELEASE_ROOM, roomId)
                .contentType(APPLICATION_JSON)
                .body(request)
                .retrieve()
                .toBodilessEntity();
    }

}
