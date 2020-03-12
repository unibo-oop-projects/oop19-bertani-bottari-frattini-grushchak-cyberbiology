package view.clock;

import java.time.LocalTime;
import java.time.temporal.ChronoUnit;

public class LogicClockImpl implements LogicClock {

    private LocalTime start;

    public LogicClockImpl() {
        start = LocalTime.now ();
    }

    @Override
    public final String getSecond() {
        String s = String.format("%02d", getIntSecond() % 60);
        return s;
    }

    @Override
    public final String getMinute() {
        String s = String.format("%02d", getIntMinute());
        return s;
    }

    @Override
    public final int getIntSecond() {
       LocalTime current = LocalTime.now();
       return (int) ChronoUnit.SECONDS.between(start, current);
    }

    @Override
    public final int getIntMinute() {
        LocalTime current = LocalTime.now();
        return (int) ChronoUnit.MINUTES.between(start, current);
    }

}
