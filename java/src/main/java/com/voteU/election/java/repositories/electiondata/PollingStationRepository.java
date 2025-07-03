package com.voteU.election.java.repositories.electiondata;

import com.voteU.election.java.entities.electiondata.PollingStations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

/**
 * Repository interface for managing PollingStations entities.
 * Extends JpaRepository to provide CRUD operations and custom queries.
 */
public interface PollingStationRepository extends JpaRepository<PollingStations, String> {

    /**
     * Finds polling stations whose zipcode starts with the given prefix and belong to the specified election.
     *
     * @param zipcode    the starting characters of the zipcode (prefix).
     * @param electionId the election ID to filter polling stations.
     * @return List of matching PollingStations.
     */
    List<PollingStations> findByZipcodeStartingWithAndElectionId(
            @Param("zipcode") String zipcode,
            @Param("electionId") String electionId);

    /**
     * Finds polling stations for the given election ID with pagination support.
     *
     * @param electionId the election ID to filter polling stations.
     * @param pageable   the pagination and sorting information.
     * @return a paginated list of PollingStations.
     */
    Page<PollingStations> findByElectionId(
            @Param("electionId") String electionId,
            Pageable pageable);

    /**
     * Finds a polling station by its unique ID.
     *
     * @param id the unique identifier of the polling station.
     * @return the PollingStations entity if found, otherwise null.
     */
    PollingStations findById(Long id);
}
