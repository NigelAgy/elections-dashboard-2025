package com.voteU.election.java.services.electiondata.database;

import com.voteU.election.java.entities.electiondata.PollingStations;
import com.voteU.election.java.exceptions.ResourceNotFoundException;
import com.voteU.election.java.repositories.electiondata.PollingStationRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service class to handle operations related to Polling Stations.
 */
@Service
public class PollingStationsService {

    private final PollingStationRepository pollingStationRepository;

    /**
     * Constructs the PollingStationsService with the provided repository.
     *
     * @param pollingStationRepository repository for accessing polling station data.
     */
    public PollingStationsService(PollingStationRepository pollingStationRepository) {
        this.pollingStationRepository = pollingStationRepository;
    }

    /**
     * Retrieves a list of polling stations by zipcode and election ID.
     * Cleans and validates the Dutch postcode format before querying.
     *
     * @param zipcode    the zipcode to search for (Dutch postcode format).
     * @param electionId the election identifier.
     * @return list of PollingStations matching the zipcode and election.
     * @throws IllegalArgumentException if the zipcode format is invalid.
     * @throws ResourceNotFoundException if no polling stations are found.
     */
    public List<PollingStations> getPollingStationsByZipCode(String zipcode, String electionId) {
        String cleanedZipcode = zipcode.replaceAll("\\s+", "").toUpperCase();

        if (!cleanedZipcode.matches("^\\d{1,4}([A-Z]{0,2})?$")) {
            throw new IllegalArgumentException("Invalid Dutch postcode format. Must start with up to 4 digits followed by up to 2 letters.");
        }

        List<PollingStations> stations = pollingStationRepository.findByZipcodeStartingWithAndElectionId(cleanedZipcode, electionId);
        if (stations.isEmpty()) {
            throw new ResourceNotFoundException("No polling stations found for the given zipcode and election.");
        }

        return stations;
    }

    /**
     * Retrieves a paginated list of polling stations by election ID.
     * Results are sorted by polling station name ascending.
     *
     * @param electionId the election identifier.
     * @param page       the page number (zero-based).
     * @param size       the number of records per page.
     * @return a Page of PollingStations for the specified election.
     * @throws ResourceNotFoundException if no polling stations are found for the page.
     */
    public Page<PollingStations> getPollingStations(String electionId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());
        Page<PollingStations> pageResult = pollingStationRepository.findByElectionId(electionId, pageable);

        if (pageResult.isEmpty()) {
            throw new ResourceNotFoundException("No polling stations found for the specified election and page.");
        }

        return pageResult;
    }

    /**
     * Retrieves a polling station by its unique ID.
     *
     * @param id the polling station ID.
     * @return the PollingStations entity if found.
     * @throws ResourceNotFoundException if no polling station is found with the given ID.
     */
    public PollingStations getPollingStationById(Long id) {
        PollingStations pollingStation = pollingStationRepository.findById(id);
        if (pollingStation == null) {
            throw new ResourceNotFoundException("Polling station with ID " + id + " not found.");
        }
        return pollingStation;
    }
}
