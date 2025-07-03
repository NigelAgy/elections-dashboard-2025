package com.voteU.election.java.services.electiondata.database;

import com.voteU.election.java.dto.PartyVotesDTO;
import com.voteU.election.java.exceptions.ResourceNotFoundException;
import com.voteU.election.java.repositories.electiondata.PollingStationPartyVotesRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service for handling operations related to party votes at polling stations.
 */
@Slf4j
@Service
public class PollingStationPartyVotesService {

    private final PollingStationPartyVotesRepository pollingStationPartyVotesRepository;

    /**
     * Constructor for PollingStationPartyVotesService.
     *
     * @param pollingStationPartyVotesRepository repository to access party votes data.
     */
    public PollingStationPartyVotesService(PollingStationPartyVotesRepository pollingStationPartyVotesRepository) {
        this.pollingStationPartyVotesRepository = pollingStationPartyVotesRepository;
    }

    /**
     * Retrieves the list of party votes for a specific election and polling station.
     *
     * @param electionId the election identifier.
     * @param pollingStationId the polling station identifier.
     * @return List of PartyVotesDTO containing party votes information.
     * @throws ResourceNotFoundException if no votes are found for given IDs.
     */
    public List<PartyVotesDTO> getPollingStationPartyVotesByElectionAndPollingStationId(String electionId, String pollingStationId) {
        List<PartyVotesDTO> votes = pollingStationPartyVotesRepository.findPollingStationPartyVotesByElectionAndPollingStationId(electionId, pollingStationId);

        if (votes == null || votes.isEmpty()) {
            throw new ResourceNotFoundException("No party votes found for polling station ID " + pollingStationId + " and election ID " + electionId);
        }

        log.info("Found {} party votes for pollingStationId={} and electionId={}", votes.size(), pollingStationId, electionId);
        return votes;
    }
}
