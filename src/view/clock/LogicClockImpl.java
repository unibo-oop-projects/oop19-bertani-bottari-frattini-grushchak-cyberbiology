package view.clock;

import java.time.Duration;
import java.time.LocalDateTime;

/**
 * Class that implements a clock from the instant of instantiation to 00:00 .
 * 
 */
public class LogicClockImpl implements LogicClock {

    private LocalDateTime start;
    private static final int SECONDS_IN_MINUTE = 60;

    /**
     * Builder that initializes the clock from the current instant to 00:00.
     */
    public LogicClockImpl() {
        start = LocalDateTime.now();
    }

    @Override
    public final String getSecond() {
        String s = String.format("%02d", getIntSecond());
        return s;
    }

    @Override
    public final String getMinute() {
        String s = String.format("%02d", getIntMinute());
        return s;
    }

    @Override
    public final int getIntSecond() {
        LocalDateTime current = LocalDateTime.now();
       return (int) (Duration.between(start, current).toSeconds() % SECONDS_IN_MINUTE);
    }

    private int getIntMinute() {
        LocalDateTime current = LocalDateTime.now();
        System.out.println(current.toString());
        return (int) Duration.between(start, current).toMinutes();
    }

}
