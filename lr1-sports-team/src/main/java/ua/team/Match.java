
package ua.team;

import java.time.LocalDateTime;

public class Match {
    private Team homeTeam;
    private Team awayTeam;
    private LocalDateTime matchDateTime;
    private String score;

    public Match(Team homeTeam, Team awayTeam, LocalDateTime dt, String score) {
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.matchDateTime = dt;
        this.score = score;
    }

    @Override
    public String toString() {
        return homeTeam.name() + " vs " + awayTeam.name() + " at " + matchDateTime + " score=" + score;
    }
}
