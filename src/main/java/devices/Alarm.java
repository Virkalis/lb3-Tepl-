package devices;

import timeserver.TimeTickEvent;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Alarm extends TimeDevice {

    private LocalTime alarmTime;
    private boolean isActive;
    private boolean hasRung;
    private LocalDateTime lastRingTime;
    private final DateTimeFormatter timeFormatter;

    public Alarm(String deviceId, String deviceName, LocalTime alarmTime) {
        super(deviceId, deviceName);
        this.alarmTime = alarmTime;
        this.isActive = true;
        this.hasRung = false;
        this.timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
    }

    @Override
    public void onTimeTick(TimeTickEvent event) {
        if (!isActive) {
            return;
        }

        LocalDateTime currentTime = event.getCurrentTime();
        LocalTime currentTimeOfDay = currentTime.toLocalTime();

        if (currentTimeOfDay.getHour() == alarmTime.getHour() &&
                currentTimeOfDay.getMinute() == alarmTime.getMinute() &&
                currentTimeOfDay.getSecond() == alarmTime.getSecond()) {

            if (!hasRung || lastRingTime == null ||
                    lastRingTime.getSecond() != currentTime.getSecond()) {

                ringAlarm(currentTime);
            }
        } else {
            hasRung = false;
        }
    }

    private void ringAlarm(LocalDateTime currentTime) {
        hasRung = true;
        lastRingTime = currentTime;

        String timeStr = currentTime.format(timeFormatter);
        System.out.println("[ЗВОНОК] " + deviceName + " ЗВОНИТ в " + timeStr + "!");
        System.out.println("   БУДИЛЬНИК: ПРОСЫПАЙСЯ!");
    }

    @Override
    public String getStatus() {
        String alarmStr = alarmTime.format(timeFormatter);
        String status = isActive ? "АКТИВЕН" : "ВЫКЛЮЧЕН";
        return String.format("%s: Будильник на %s [%s]",
                deviceName, alarmStr, status);
    }

    public void setActive(boolean active) {
        this.isActive = active;
        if (!active) {
            hasRung = false;
        }
    }

    public void setAlarmTime(LocalTime newAlarmTime) {
        this.alarmTime = newAlarmTime;
        this.hasRung = false;
        System.out.println("[Настройка] Время утреннего будильника изменено на: " + alarmTime);
    }

    public boolean isActive() {
        return isActive;
    }

    public LocalTime getAlarmTime() {
        return alarmTime;
    }
}