package com.voteU.election.java.controller.electiondata.database;

import com.voteU.election.java.entities.electiondata.PollingStations;
import com.voteU.election.java.services.electiondata.database.PollingStationsService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for managing Polling Stations.
 * Provides endpoints to search polling stations by zipcode,
 * retrieve paginated polling stations list, and get details by ID.
 */
@RestController
@RequestMapping("api/pollingstations")
public class PollingStationsController {

    private final PollingStationsService pollingStationsService;

    /**
     * Constructor to inject PollingStationsService.
     *
     * @param pollingStationsService the service to handle polling stations logic.
     */
    public PollingStationsController(PollingStationsService pollingStationsService) {
        this.pollingStationsService = pollingStationsService;
    }

    /**
     * Endpoint to get a list of polling stations filtered by zipcode and election ID.
     *
     * @param zipcode    the zipcode to search for.
     * @param electionId the election ID (default: "TK2021").
     * @return list of PollingStations matching the criteria.
     */
    @GetMapping("/search")
    public List<PollingStations> getPollingStationsByZipcode(
            @RequestParam String zipcode,
            @RequestParam(defaultValue = "TK2021") String electionId
    ) {
        return pollingStationsService.getPollingStationsByZipCode(zipcode, electionId);
    }

    /**
     * Endpoint to get a paginated list of polling stations for a specific election.
     *
     * @param electionId the election ID (default: "TK2021").
     * @param page       the page number, zero-based (default: 0).
     * @param size       the page size (default: 15).
     * @return paginated Page of PollingStations.
     */
    @GetMapping
    public Page<PollingStations> getPollingStations(
            @RequestParam(defaultValue = "TK2021") String electionId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "15") int size
    ) {
        return pollingStationsService.getPollingStations(electionId, page, size);
    }

    /**
     * Endpoint to get a polling station by its ID.
     *
     * @param id the polling station ID.
     * @return the PollingStations entity.
     */
    @GetMapping("/{id}")
    public PollingStations getPollingStationById(@PathVariable Long id) {
        return pollingStationsService.getPollingStationById(id);
    }

}
