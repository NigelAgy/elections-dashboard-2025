package com.voteU.election.java.entities.electiondata;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/**
 * Entity representing a polling station within an election.
 */
@Getter
@Setter
@Entity
@Table(name = "pollingstations")
public class PollingStations {

    /**
     * Auto-generated primary key for the polling station entity.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Unique identifier for the polling station.
     */
    @Column(name = "pollingstation_id")
    private String pollingStationId;

    /**
     * Identifier for the authority responsible for the polling station.
     */
    @Column(name = "authority_id")
    private String authorityId;

    /**
     * Name of the authority responsible for the polling station.
     */
    @Column(name = "authority_name")
    private String authorityName;

    /**
     * Identifier of the election to which this polling station belongs.
     */
    @Column(name = "election_id")
    private String electionId;

    /**
     * Name of the polling station.
     */
    @Column(name = "name")
    private String name;

    /**
     * Total number of votes cast at this polling station.
     */
    @Column(name = "votes")
    private int votes;

    /**
     * Zipcode where the polling station is located.
     */
    @Column(name = "zipcode")
    private String zipcode;

    /**
     * Default constructor required by JPA.
     */
    public PollingStations() {
    }
}
