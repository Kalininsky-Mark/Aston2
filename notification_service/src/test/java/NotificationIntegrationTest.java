import org.example.dto.Operation;
import org.example.dto.UserEventDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.test.context.EmbeddedKafka;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@EmbeddedKafka(partitions = 1, topics = "user-events")
class NotificationIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void restEndpointSendsEmail() {
        UserEventDto event = new UserEventDto(Operation.DELETE, "a@b.ru");

        ResponseEntity<String> response = restTemplate.postForEntity(
                "/api/notifications/email", event, String.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).contains("sent");
    }

    @Test
    void invalidEmailReturnsBadRequest() {
        UserEventDto event = new UserEventDto(Operation.CREATE, "");

        ResponseEntity<String> response = restTemplate.postForEntity(
                "/api/notifications/email", event, String.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    }
}