package tn.autoloc;

import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.bean.override.mockito.MockitoSpyBean;
import org.springframework.test.context.bean.override.mockito.MockReset;
import tn.autoloc.entities.Vehicule;
import tn.autoloc.repositories.AgenceRepository;
import tn.autoloc.repositories.VehiculeRepository;
import tn.autoloc.services.VehiculeService;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.awaitility.Awaitility.await;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.verify;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT, properties = {
        "spring.datasource.url=jdbc:h2:mem:autoloc_aop;MODE=MySQL",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "spring.jpa.show-sql=false",
        "logging.level.org.hibernate.SQL=INFO"
})
@ExtendWith(OutputCaptureExtension.class)
class AutoLocApplicationTests {

    @LocalServerPort
    private int port;

    @Autowired
    private VehiculeService vehiculeService;

    @MockitoSpyBean
    private VehiculeRepository vehiculeRepository;

    @MockitoSpyBean(reset = MockReset.NONE)
    private AgenceRepository agenceRepository;

    @Test
    void applicationServesHttpAndLogsServiceCall(CapturedOutput output) throws Exception {
        HttpRequest request = HttpRequest.newBuilder(URI.create("http://localhost:" + port + "/vehicule/42"))
                .timeout(Duration.ofSeconds(10))
                .build();
        HttpResponse<String> response = HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());
        assertThat(response.statusCode()).isEqualTo(200);
        assertThat(response.body()).isIn("null", "");
        assertThat(output).containsSubsequence("Before - Methode appelée : chercherParId | Paramètres : [42]",
                "After - Methode terminée : chercherParId");
        assertThat(output).containsPattern("Around - chercherParId exécutée en [\\d.]+ ms");
    }

    @Test
    void warnsWhenExistingServiceCallExceedsOneSecond(CapturedOutput output) {
        doAnswer(invocation -> {
            Thread.sleep(1100);
            return Optional.empty();
        }).when(vehiculeRepository).findById(43L);

        assertThat(vehiculeService.chercherParId(43L)).isEmpty();
        assertThat(output).contains("Around - chercherParId dépasse 1000 ms");
    }

    @Test
    void logsAndPropagatesBusinessException(CapturedOutput output) {
        assertThatThrownBy(() -> vehiculeService.modifier(44L, new Vehicule()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Véhicule introuvable : 44");

        assertThat(output).contains("AfterThrowing - Méthode : modifier | Type : "
                + "java.lang.IllegalArgumentException | Message : Véhicule introuvable : 44",
                "After - Methode terminée : modifier", "Around - modifier exécutée en");
    }

    @Test
    void existingScheduledMethodsRun(CapturedOutput output) {
        await().atMost(Duration.ofSeconds(20)).untilAsserted(() -> {
            verify(agenceRepository).findAll();
            assertThat(output).contains("After - Methode terminée : actualiserEtatVehicules",
                    "After - Methode terminée : genererRapportVehicules");
        });
    }
}
