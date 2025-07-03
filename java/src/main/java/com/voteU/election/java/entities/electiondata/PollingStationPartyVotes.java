package com.voteU.election.java.entities.electiondata;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/**
 * Entity representing the votes received by a party at a specific polling station during an election.
 */
@Getter
@Setter
@Entity
@Table(name = "pollingstation_party_votes")
public class PollingStationPartyVotes {

    /**
     * Primary key identifier for the PollingStationPartyVotes entity.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    /**
     * Identifier of the election this vote record belongs to.
     */
    @Column(name = "election_id")
    private String electionId;

    /**
     * Identifier of the polling station where the votes were cast.
     */
    @Column(name = "pollingstation_id")
    private String pollingStationId;

    /**
     * Identifier of the party receiving the votes.
     */
    @Column(name = "party_id")
    private int partyId;

    /**
     * Number of votes received by the party at the polling station.
     */
    @Column(name = "votes")
    private int votes;

    /**
     * Default constructor required by JPA.
     */
    public PollingStationPartyVotes() {
    }
}
