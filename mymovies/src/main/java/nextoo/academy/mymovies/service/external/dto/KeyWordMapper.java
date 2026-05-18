package nextoo.academy.mymovies.service.external.dto;

import nextoo.academy.mymovies.model.KeyWord;

import java.util.List;

public class KeyWordMapper {
    private KeyWordMapper() {
    }

    public static List<KeyWord> listToModel(KeyWordSearchDTO keyWordSearchDTO) {
        return listToModel(keyWordSearchDTO.keywords());
    }

    public static List<KeyWord> listToModel(List<KeyWordDTO> list) {
        return list.stream()
                .map(KeyWordMapper::mapToModel)
                .toList();
    }

    public static KeyWord mapToModel(KeyWordDTO keyWordDTO) {
        return new KeyWord(keyWordDTO.id(), keyWordDTO.name());
    }
}
