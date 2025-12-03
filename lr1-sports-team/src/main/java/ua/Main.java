
package ua;

import ua.team.*;
import java.time.LocalDateTime;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Player p = Player.of("john","doe", PlayerPosition.DEFENDER, 5);
        Team t = Team.empty("Tigers", "Football");
        t.players().add(p);

        Coach c = new Coach("Mike", "Stone", CoachRole.HEAD_COACH);

        Match m = new Match(t, Team.empty("Eagles","Football"), LocalDateTime.now(), "2:1");

        System.out.println(p);
        System.out.println(c);
        System.out.println(t);
        System.out.println(m);
    }
}
