package decorators;

import devices.TimeDevice;
import timeserver.TimeTickEvent;

import java.time.LocalTime;

public class AlarmDecorator extends TimeDeviceDecorator {

    private LocalTime alarmTime;
    private boolean isActive;
    private boolean hasRung;

    public AlarmDecorator(TimeDevice decoratedDevice, LocalTime alarmTime) {
        super(decoratedDevice);
        this.alarmTime = alarmTime;
        this.isActive = true;
        this.hasRung = false;
    }

    @Override
    protected void performDecoratorAction(TimeTickEvent event) {
        if (!isActive) {
            return;
        }

        if (isAlarmTime(event.getCurrentTime().toLocalTime())) {
            if (!hasRung) {
                ringAlarm(event);
                hasRung = true;
            }
        } else {
            hasRung = false;
        }
    }

    private boolean isAlarmTime(LocalTime currentTime) {
        return currentTime.getHour() == alarmTime.getHour() &&
                currentTime.getMinute() == alarmTime.getMinute() &&
                currentTime.getSecond() == alarmTime.getSecond();
    }

    private void ringAlarm(TimeTickEvent event) {
        System.out.println("[БУДИЛЬНИК] " + decoratedDevice.getDeviceName() +
                ": СРАБОТАЛ БУДИЛЬНИК на " + alarmTime + "!");
        System.out.println("   Текущее время: " +
                event.getCurrentTime().toLocalTime());
    }

    @Override
    public String getStatus() {
        String baseStatus = super.getStatus();
        String alarmStatus = isActive ?
                String.format(" + Будильник на %s", alarmTime) :
                " + Будильник выключен";
        return baseStatus + alarmStatus;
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
        System.out.println("[Настройка] Время будильника в гостиной изменено на: " + alarmTime);
    }

    public LocalTime getAlarmTime() {
        return alarmTime;
    }
}