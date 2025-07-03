package com.voteU.election.java.dto;

import lombok.Getter;
import lombok.Setter;

/**
 * Data Transfer Object representing the vote count for a political party in a polling station.
 */
@Getter
@Setter
public class PartyVotesDTO {

    /**
     * Unique identifier of the party.
     */
    int id;

    /**
     * Name of the party.
     */
    private String partyName;

    /**
     * Number of votes received by the party.
     */
    private int votes;

    /**
     * Constructs a PartyVotesDTO with the specified party id, party name, and vote count.
     *
     * @param id the party identifier
     * @param partyName the name of the party
     * @param votes the number of votes received
     */
    public PartyVotesDTO(int id, String partyName, int votes) {
        this.id = id;
        this.partyName = partyName;
        this.votes = votes;
    }
}
