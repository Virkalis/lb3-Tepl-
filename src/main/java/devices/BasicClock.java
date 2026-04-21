package devices;

import timeserver.TimeTickEvent;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BasicClock extends TimeDevice {

    private LocalDateTime currentTime;
    private final DateTimeFormatter timeFormatter;

    public BasicClock(String deviceId, String deviceName) {
        super(deviceId, deviceName);
        this.currentTime = LocalDateTime.now();
        this.timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
    }

    @Override
    public void onTimeTick(TimeTickEvent event) {
        this.currentTime = event.getCurrentTime();

        if (event.getSecond() % 10 == 0) {
            System.out.println(getStatus());
        }
    }

    @Override
    public String getStatus() {
        String timeStr = currentTime.format(timeFormatter);
        return String.format("%s: Время = %s", deviceName, timeStr);
    }

    public LocalDateTime getCurrentTime() {
        return currentTime;
    }
}