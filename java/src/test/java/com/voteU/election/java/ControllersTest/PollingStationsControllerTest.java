package com.voteU.election.java.ControllersTest;

import com.voteU.election.java.controller.electiondata.database.PollingStationsController;
import com.voteU.election.java.entities.electiondata.PollingStations;
import com.voteU.election.java.services.electiondata.database.PollingStationsService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.data.domain.*;

import java.util.List;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PollingStationsControllerTest {

    @Mock
    private PollingStationsService pollingStationsService;

    @InjectMocks
    private PollingStationsController pollingStationsController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getPollingStationsByZipcode_ReturnsPollingStationsList() {
        String zipcode = "1234AB";
        String electionId = "TK2021";

        List<PollingStations> mockList = new ArrayList<>();
        PollingStations ps = new PollingStations();
        ps.setId(1L);
        ps.setZipcode(zipcode);
        ps.setElectionId(electionId);
        mockList.add(ps);

        when(pollingStationsService.getPollingStationsByZipCode(zipcode, electionId)).thenReturn(mockList);

        List<PollingStations> result = pollingStationsController.getPollingStationsByZipcode(zipcode, electionId);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(zipcode, result.get(0).getZipcode());
        verify(pollingStationsService, times(1)).getPollingStationsByZipCode(zipcode, electionId);
    }

    @Test
    void getPollingStations_ReturnsPagedPollingStations() {
        String electionId = "TK2021";
        int page = 0;
        int size = 2;

        List<PollingStations> stations = new ArrayList<>();
        PollingStations ps1 = new PollingStations();
        ps1.setId(1L);
        PollingStations ps2 = new PollingStations();
        ps2.setId(2L);
        stations.add(ps1);
        stations.add(ps2);

        Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());
        Page<PollingStations> mockPage = new PageImpl<>(stations, pageable, stations.size());

        when(pollingStationsService.getPollingStations(electionId, page, size)).thenReturn(mockPage);

        Page<PollingStations> result = pollingStationsController.getPollingStations(electionId, page, size);

        assertNotNull(result);
        assertEquals(2, result.getContent().size());
        assertEquals(2, result.getTotalElements());
        verify(pollingStationsService, times(1)).getPollingStations(electionId, page, size);
    }

    @Test
    void getPollingStationById_ReturnsPollingStation() {
        Long id = 1L;

        PollingStations ps = new PollingStations();
        ps.setId(id);

        when(pollingStationsService.getPollingStationById(id)).thenReturn(ps);

        PollingStations result = pollingStationsController.getPollingStationById(id);

        assertNotNull(result);
        assertEquals(id, result.getId());
        verify(pollingStationsService, times(1)).getPollingStationById(id);
    }

    @Test
    void getPollingStationsByZipcode_ThrowsException_WhenServiceThrows() {
        String zipcode = "1234AB";
        String electionId = "TK2021";

        when(pollingStationsService.getPollingStationsByZipCode(zipcode, electionId)).thenThrow(new IllegalArgumentException("Invalid zipcode"));

        Exception exception = assertThrows(IllegalArgumentException.class, () ->
                pollingStationsController.getPollingStationsByZipcode(zipcode, electionId));

        assertEquals("Invalid zipcode", exception.getMessage());
        verify(pollingStationsService, times(1)).getPollingStationsByZipCode(zipcode, electionId);
    }

    @Test
    void getPollingStations_ThrowsException_WhenServiceThrows() {
        String electionId = "TK2021";
        int page = 0;
        int size = 15;

        when(pollingStationsService.getPollingStations(electionId, page, size)).thenThrow(new RuntimeException("Service error"));

        Exception exception = assertThrows(RuntimeException.class, () ->
                pollingStationsController.getPollingStations(electionId, page, size));

        assertEquals("Service error", exception.getMessage());
        verify(pollingStationsService, times(1)).getPollingStations(electionId, page, size);
    }

    @Test
    void getPollingStationById_ThrowsException_WhenServiceThrows() {
        Long id = 1L;

        when(pollingStationsService.getPollingStationById(id)).thenThrow(new RuntimeException("Not found"));

        Exception exception = assertThrows(RuntimeException.class, () ->
                pollingStationsController.getPollingStationById(id));

        assertEquals("Not found", exception.getMessage());
        verify(pollingStationsService, times(1)).getPollingStationById(id);
    }
}
