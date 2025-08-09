package com.example.demo.route;

import java.io.InputStream;
import java.util.List;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

import com.example.demo.model.Participant;

import io.owenrbee.xls.xls2pojo.Xls2Pojo;
import com.example.demo.repository.ParticipantRepository;
import lombok.extern.slf4j.Slf4j;

/**
 * @author owenrbee@gmail.com
 * 
 *         Defines a Camel route to process an Excel file containing participant
 *         data.
 *         <p>
 *         This route reads an Excel file, converts its content into a list of
 *         {@link Participant} objects,
 *         and then saves each participant to the database via the
 *         {@link ParticipantRepository}.
 */
@Component
@Slf4j
public class ParticipantRoute extends RouteBuilder {

    private ParticipantRepository participantRepository;

    /**
     * Constructs a new ParticipantRoute with the specified repository.
     *
     * @param participantRepository the repository for saving participants
     */
    public ParticipantRoute(ParticipantRepository participantRepository) {
        this.participantRepository = participantRepository;
    }

    /**
     * Configures the Camel route.
     * <p>
     * The route performs the following steps:
     * <ol>
     * <li>Reads the file {@code sample-01.xlsx} from the {@code ./sample}
     * directory.</li>
     * <li>Converts the Excel file content to a list of {@link Participant}
     * objects.</li>
     * <li>Splits the list into individual participants.</li>
     * <li>Logs each participant's details.</li>
     * <li>Saves each participant to the database.</li>
     * </ol>
     *
     * @throws Exception if an error occurs during route configuration
     */
    @Override
    public void configure() throws Exception {
        // extract
        from("file://./sample?fileName=sample-01.xlsx&noop=true")
                .log("Processing file: ${file:name}")
                // transform
                .process(exchange -> {
                    InputStream excelInputStream = exchange.getIn().getBody(InputStream.class);
                    List<Participant> participants = Xls2Pojo.convert(excelInputStream, Participant.class);
                    exchange.getIn().setBody(participants);
                })
                .split(body())
                // load
                .process(exchange -> {
                    Participant participant = exchange.getIn().getBody(Participant.class);
                    log.info(null == participant ? "null participant" : participant.toString());
                    participantRepository.save(participant);
                })
                .end();
    }
}
