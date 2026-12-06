import org.example.dto.EmailSendRequest;
import org.example.dto.Operation;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.test.context.EmbeddedKafka;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@EmbeddedKafka(partitions = 1, topics = "user-events")
class NotificationIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void restEndpointSendsEmail() {
        EmailSendRequest request = new EmailSendRequest(Operation.DELETE, "a@b.ru");

        ResponseEntity<Map> response = restTemplate.postForEntity(
                "/api/notifications/email", request, Map.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.ACCEPTED);
        assertThat(response.getBody()).containsKey("status");
    }

    @Test
    void invalidEmailReturnsBadRequest() {
        EmailSendRequest request = new EmailSendRequest(Operation.CREATE, "");

        ResponseEntity<Map> response = restTemplate.postForEntity(
                "/api/notifications/email", request, Map.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody()).containsKey("message");
    }
}