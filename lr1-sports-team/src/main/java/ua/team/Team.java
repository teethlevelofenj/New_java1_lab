
package ua.team;

import java.util.ArrayList;
import java.util.List;

// record for Lab2
public record Team(String name, String sport, List<Player> players) {

    public Team {
        ua.util.ValidationHelper.requireNonEmpty(name, "name");
        ua.util.ValidationHelper.requireNonEmpty(sport, "sport");
        if (players == null) players = new ArrayList<>();
    }

    public static Team empty(String name, String sport) {
        return new Team(name, sport, new ArrayList<>());
    }
}
