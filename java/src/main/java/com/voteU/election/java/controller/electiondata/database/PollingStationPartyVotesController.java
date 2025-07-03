package com.voteU.election.java.controller.electiondata.database;

import com.voteU.election.java.dto.PartyVotesDTO;
import com.voteU.election.java.services.electiondata.database.PollingStationPartyVotesService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for managing party votes at polling stations.
 * Provides endpoint to fetch party votes by election ID and polling station ID.
 */
@RestController
@RequestMapping("/api/pollingstation-party-votes")
public class PollingStationPartyVotesController {

    private static final Logger logger = LoggerFactory.getLogger(PollingStationPartyVotesController.class);
    private final PollingStationPartyVotesService pollingStationPartyVotesService;

    /**
     * Constructor to inject PollingStationPartyVotesService.
     *
     * @param pollingStationPartyVotesService the service handling party votes logic.
     */
    public PollingStationPartyVotesController(PollingStationPartyVotesService pollingStationPartyVotesService) {
        this.pollingStationPartyVotesService = pollingStationPartyVotesService;
    }

    /**
     * GET endpoint to retrieve party votes for a given election and polling station.
     *
     * @param electionId      the ID of the election.
     * @param pollingStationId the ID of the polling station.
     * @return ResponseEntity containing the list of PartyVotesDTO.
     */
    @GetMapping("/{electionId}/{pollingStationId}")
    public ResponseEntity<List<PartyVotesDTO>> getPartyVotes(
            @PathVariable String electionId,
            @PathVariable String pollingStationId) {

        logger.info("Fetching party votes for electionId={} and pollingStationId={}", electionId, pollingStationId);

        List<PartyVotesDTO> votes = pollingStationPartyVotesService
                .getPollingStationPartyVotesByElectionAndPollingStationId(electionId, pollingStationId);

        return ResponseEntity.ok(votes);
    }
}
