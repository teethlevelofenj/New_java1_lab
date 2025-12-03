
package ua.team;

import java.time.LocalDateTime;

public class TrainingSession {
    private LocalDateTime sessionDateTime;
    private int duration;
    private Team team;

    public TrainingSession(LocalDateTime sessionDateTime, int duration, Team team) {
        this.sessionDateTime = sessionDateTime;
        this.duration = duration;
        this.team = team;
    }

    @Override
    public String toString() {
        return "Training " + team.name() + " at " + sessionDateTime + " duration " + duration + "min";
    }
}
