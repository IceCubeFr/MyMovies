package nextoo.academy.mymovies.service.external.dto;

import nextoo.academy.mymovies.model.KeyWord;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class KeyWordMapperTest {

    @Test
    void shouldMapDtoToModel() {
        // GIVEN
        KeyWordDTO dto = new KeyWordDTO(1, "action");
        // WHEN
        KeyWord result = KeyWordMapper.mapToModel(dto);
        // THEN
        KeyWord expected = new KeyWord(1, "action");
        assertEquals(expected, result);
    }

    @Test
    void shouldMapListOfDtoToModel() {
        // GIVEN
        List<KeyWordDTO> dtoList = List.of(
                new KeyWordDTO(1, "action"),
                new KeyWordDTO(2, "sci-fi")
        );
        // WHEN
        List<KeyWord> result = KeyWordMapper.listToModel(dtoList);
        // THEN
        List<KeyWord> expected = List.of(
                new KeyWord(1, "action"),
                new KeyWord(2, "sci-fi")
        );
        assertEquals(expected, result);
    }

    @Test
    void shouldMapKeyWordSearchToModel() {
        // GIVEN
        KeyWordSearchDTO searchDto = new KeyWordSearchDTO(List.of(
                new KeyWordDTO(1, "action"),
                new KeyWordDTO(2, "sci-fi")
        ));
        // WHEN
        List<KeyWord> result = KeyWordMapper.listToModel(searchDto);
        // THEN
        List<KeyWord> expected = List.of(
                new KeyWord(1, "action"),
                new KeyWord(2, "sci-fi")
        );
        assertEquals(expected, result);
    }
}