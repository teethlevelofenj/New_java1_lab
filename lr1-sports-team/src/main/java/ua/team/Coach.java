
package ua.team;

// record for Lab2
public record Coach(String firstName, String lastName, CoachRole role) {
    public Coach {
        ua.util.ValidationHelper.requireNonEmpty(firstName, "firstName");
        ua.util.ValidationHelper.requireNonEmpty(lastName, "lastName");
        if (role == null) throw new IllegalArgumentException("role required");
    }
}
