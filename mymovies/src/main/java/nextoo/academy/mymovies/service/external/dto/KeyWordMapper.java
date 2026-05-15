package nextoo.academy.mymovies.service.external.dto;

import nextoo.academy.mymovies.model.KeyWord;

import java.util.List;

public class KeyWordMapper {
    public static List<KeyWord> listToModel(KeyWordSearchDTO keyWordSearchDTO) {
        return keyWordSearchDTO.keywords().stream()
                .map(KeyWordMapper::mapToModel)
                .toList();
    }
    public static KeyWord mapToModel(KeyWordDTO keyWordDTO) {
        return new KeyWord(keyWordDTO.id(), keyWordDTO.name());
    }
}
