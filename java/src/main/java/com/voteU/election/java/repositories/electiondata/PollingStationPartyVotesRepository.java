package com.voteU.election.java.repositories.electiondata;

import com.voteU.election.java.dto.PartyVotesDTO;
import com.voteU.election.java.entities.electiondata.PollingStationPartyVotes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

/**
 * Repository interface for accessing polling station party votes data.
 * Extends JpaRepository to provide CRUD operations and custom query methods.
 */
public interface PollingStationPartyVotesRepository extends JpaRepository<PollingStationPartyVotes, Long> {

    /**
     * Retrieves a list of PartyVotesDTO for a given election ID and polling station ID.
     * This query joins the PollingStationPartyVotes and Parties entities to get party details along with votes.
     *
     * @param electionId       the election identifier.
     * @param pollingStationId the polling station identifier.
     * @return List of PartyVotesDTO containing party ID, party name, and votes.
     */
    @Query("SELECT new com.voteU.election.java.dto.PartyVotesDTO(p.partyId, p.name, ppv.votes) " +
            "FROM PollingStationPartyVotes ppv " +
            "JOIN Parties p ON ppv.partyId = p.partyId AND ppv.electionId = p.electionId " +
            "WHERE ppv.electionId = :electionId AND ppv.pollingStationId = :pollingStationId ")
    List<PartyVotesDTO> findPollingStationPartyVotesByElectionAndPollingStationId(
            @Param("electionId") String electionId,
            @Param("pollingStationId") String pollingStationId);
}
