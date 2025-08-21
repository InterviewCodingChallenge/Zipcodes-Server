package net.interviewcodingchallenge.zipcodesserver.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.web.server.ResponseStatusException;
import net.interviewcodingchallenge.zipcodesserver.models.SubmissionDTO;
import net.interviewcodingchallenge.zipcodesserver.models.ZipCodeRange;
import net.interviewcodingchallenge.zipcodesserver.services.ZipCodeServices;


class ZipCodesControllerTest {

    @Mock
    private ZipCodeServices zipCodeService;

    @InjectMocks
    private ZipCodesController controller;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        controller.restrictionCodes = new String[] {"A", "B", "C"};
    }

    @Test
    void getZipCodeRange_returnsAll_whenNoParams() {
        List<ZipCodeRange> expected = List.of(new ZipCodeRange());
        when(zipCodeService.getZipCodeRanges()).thenReturn(expected);

        List<ZipCodeRange> result = controller.getZipCodeRange(null, null);

        assertThat(result).isEqualTo(expected);
    }


    @Test
    void getZipCodeRange_throwsException_whenInvalidParams() {
        assertThatThrownBy(() -> controller.getZipCodeRange("A", null))
            .isInstanceOf(ResponseStatusException.class)
            .hasFieldOrPropertyWithValue("status", HttpStatus.UNPROCESSABLE_ENTITY);
    }

    @Test
    void postZipCodeRange_returnsAdded_whenValid() {
        SubmissionDTO dto = new SubmissionDTO("A", 10000, 20000);
        BindingResult bindingResult = mock(BindingResult.class);
        when(bindingResult.hasErrors()).thenReturn(false);
        ZipCodeRange expected = new ZipCodeRange();
        when(zipCodeService.addZipCodeRange(dto)).thenReturn(expected);

        ZipCodeRange result = controller.postZipCodeRange(dto, bindingResult);

        assertThat(result).isEqualTo(expected);
    }



    @Test
    void deleteZipCodeRange_returnsDeleted() {
        ZipCodeRange expected = new ZipCodeRange();
        when(zipCodeService.deleteZipCodeRange(any())).thenReturn(expected);

        ZipCodeRange result = controller.deleteZipCodeRange("A", "10000", "20000");

        assertThat(result).isEqualTo(expected);
        verify(zipCodeService).deleteZipCodeRange(any());
    }

    @Test
    void deleteZipCodeRangeById_callsService() {
        doNothing().when(zipCodeService).deleteById("id123");

        controller.deleteZipCodeRangeById("id123");

        verify(zipCodeService).deleteById("id123");
    }

    @Test
    void getRestrictionCodes_returnsRestrictionCodes() {
        List<String> result = controller.getRestrictionCodes();

        assertThat(result).containsExactly("A", "B", "C");
    }
}