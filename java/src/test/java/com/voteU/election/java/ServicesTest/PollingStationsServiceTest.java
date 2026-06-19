package com.voteU.election.java.ServicesTest;

import com.voteU.election.java.entities.electiondata.PollingStations;
import com.voteU.election.java.exceptions.ResourceNotFoundException;
import com.voteU.election.java.repositories.electiondata.PollingStationRepository;
import com.voteU.election.java.services.electiondata.database.PollingStationsService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.data.domain.*;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

class PollingStationsServiceTest {

    @Mock
    private PollingStationRepository pollingStationRepository;

    @InjectMocks
    private PollingStationsService pollingStationsService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getPollingStationsByZipCode_whenValidZipcode_shouldReturnList() {
        String zipcode = "1234AB";
        String electionId = "TK2021";

        List<PollingStations> stations = new ArrayList<>();
        stations.add(new PollingStations());

        when(pollingStationRepository.findByZipcodeStartingWithAndElectionId(zipcode, electionId))
                .thenReturn(stations);

        List<PollingStations> result = pollingStationsService.getPollingStationsByZipCode(zipcode, electionId);

        assertThat(result).isNotEmpty();
        verify(pollingStationRepository).findByZipcodeStartingWithAndElectionId(zipcode, electionId);
    }

    @Test
    void getPollingStationsByZipCode_whenInvalidZipcode_shouldThrowIllegalArgumentException() {
        String invalidZipcode = "AB1234";
        String electionId = "TK2021";

        assertThatThrownBy(() -> pollingStationsService.getPollingStationsByZipCode(invalidZipcode, electionId))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Invalid Dutch postcode format");

        verifyNoInteractions(pollingStationRepository);
    }

    @Test
    void getPollingStationsByZipCode_whenNoStationsFound_shouldThrowResourceNotFoundException() {
        String zipcode = "1234AB";
        String electionId = "TK2021";

        when(pollingStationRepository.findByZipcodeStartingWithAndElectionId(zipcode, electionId))
                .thenReturn(new ArrayList<>());

        assertThatThrownBy(() -> pollingStationsService.getPollingStationsByZipCode(zipcode, electionId))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("No polling stations found for the given zipcode and election.");
    }

    @Test
    void getPollingStations_whenPageHasData_shouldReturnPage() {
        String electionId = "TK2021";
        int page = 0;
        int size = 10;

        PollingStations pollingStation = new PollingStations();
        List<PollingStations> content = List.of(pollingStation);
        Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());
        Page<PollingStations> mockPage = new PageImpl<>(content, pageable, 1);

        when(pollingStationRepository.findByElectionId(electionId, pageable)).thenReturn(mockPage);

        Page<PollingStations> result = pollingStationsService.getPollingStations(electionId, page, size);

        assertThat(result).isNotNull();
        assertThat(result.getContent()).isNotEmpty();
        verify(pollingStationRepository).findByElectionId(electionId, pageable);
    }

    @Test
    void getPollingStations_whenPageIsEmpty_shouldThrowResourceNotFoundException() {
        String electionId = "TK2021";
        int page = 0;
        int size = 10;

        Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());
        Page<PollingStations> emptyPage = Page.empty(pageable);

        when(pollingStationRepository.findByElectionId(electionId, pageable)).thenReturn(emptyPage);

        assertThatThrownBy(() -> pollingStationsService.getPollingStations(electionId, page, size))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("No polling stations found for the specified election and page.");
    }

    @Test
    void getPollingStationById_whenStationExists_shouldReturnStation() {

        Long id = 1L;
        PollingStations pollingStation = new PollingStations();

        when(pollingStationRepository.findById(id)).thenReturn(pollingStation);

        PollingStations result = pollingStationsService.getPollingStationById(id);

        assertThat(result).isEqualTo(pollingStation);
        verify(pollingStationRepository).findById(id);
    }

    @Test
    void getPollingStationById_whenStationNotFound_shouldThrowResourceNotFoundException() {

        Long id = 1L;

        when(pollingStationRepository.findById(id)).thenReturn(null);

        assertThatThrownBy(() -> pollingStationsService.getPollingStationById(id))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Polling station with ID 1 not found.");
    }
}
