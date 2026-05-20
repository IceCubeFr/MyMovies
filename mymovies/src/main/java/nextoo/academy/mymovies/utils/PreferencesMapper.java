package nextoo.academy.mymovies.utils;

import nextoo.academy.mymovies.data.entities.PreferencesEntity;
import nextoo.academy.mymovies.model.Preferences;

public class PreferencesMapper {
    private PreferencesMapper() {}
    public static Preferences mapPreferences(PreferencesEntity preferences) {
        if(preferences == null) {
            return null;
        }
        return new Preferences(preferences.getId(), preferences.getGenre(), preferences.getKeyWords(), preferences.getPeople(), preferences.getAdultOnly());
    }
}
