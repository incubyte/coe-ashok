package theatricalplays;

import java.util.Map;

public class PlayTypes {

    private static final Map<String, PlayType> TYPES = Map.of(
            "tragedy", new Tragedy(),
            "comedy", new Comedy(),
            "history", new History(),
            "pastoral", new Pastoral()

    );

    public static PlayType of(String type) {
        PlayType playType = TYPES.get(type);
        if (playType == null) {
            throw new Error("unknown type: %s".formatted(type));
        }
        return playType;
    }
}