
package ua.team;

import ua.util.Utils;

public class Player {
    private String firstName;
    private String lastName;
    private PlayerPosition position;
    private int number;

    public Player(String firstName, String lastName, PlayerPosition position, int number) {
        setFirstName(firstName);
        setLastName(lastName);
        setPosition(position);
        setNumber(number);
    }

    public static Player of(String fn, String ln, PlayerPosition pos, int num) {
        return new Player(fn, ln, pos, num);
    }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) {
        ua.util.ValidationHelper.requireNonEmpty(firstName, "firstName");
        this.firstName = Utils.capitalize(firstName);
    }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) {
        ua.util.ValidationHelper.requireNonEmpty(lastName, "lastName");
        this.lastName = Utils.capitalize(lastName);
    }

    public PlayerPosition getPosition() { return position; }
    public void setPosition(PlayerPosition position) {
        if (position == null) throw new IllegalArgumentException("position required");
        this.position = position;
    }

    public int getNumber() { return number; }
    public void setNumber(int number) {
        ua.util.ValidationHelper.requirePositive(number, "number");
        this.number = number;
    }

    @Override
    public String toString() {
        return firstName + " " + lastName + " #" + number + " (" + position + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Player p)) return false;
        return number == p.number && firstName.equals(p.firstName) && lastName.equals(p.lastName);
    }

    @Override
    public int hashCode() {
        return firstName.hashCode() + 31*lastName.hashCode() + number;
    }
}
