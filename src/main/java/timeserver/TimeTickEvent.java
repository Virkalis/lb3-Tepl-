package timeserver;

import java.time.LocalDateTime;

/**
 * Событие тика времени - содержит информацию о текущем времени
 */
public class TimeTickEvent {

    private final LocalDateTime currentTime;
    private final long tickNumber;

    public TimeTickEvent(LocalDateTime currentTime, long tickNumber) {
        this.currentTime = currentTime;
        this.tickNumber = tickNumber;
    }

    public LocalDateTime getCurrentTime() {
        return currentTime;
    }

    public long getTickNumber() {
        return tickNumber;
    }

    public int getSecond() {
        return currentTime.getSecond();
    }

    public int getMinute() {
        return currentTime.getMinute();
    }

    public int getHour() {
        return currentTime.getHour();
    }

    @Override
    public String toString() {
        return String.format("Tick #%d - Time: %s",
                tickNumber, currentTime.toString());
    }
}