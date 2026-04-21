package devices;

import observer.TimeObserver;
import timeserver.TimeTickEvent;

/**
 * Абстрактный класс устройства времени
 * Базовый класс для всех устройств, которые следят за временем
 */
public abstract class TimeDevice implements TimeObserver {

    protected final String deviceId;
    protected final String deviceName;

    public TimeDevice(String deviceId, String deviceName) {
        this.deviceId = deviceId;
        this.deviceName = deviceName;
    }

    @Override
    public String getObserverId() {
        return deviceId;
    }

    public String getDeviceName() {
        return deviceName;
    }

    @Override
    public abstract void onTimeTick(TimeTickEvent event);

    /**
     * Получить текущее состояние устройства
     */
    public abstract String getStatus();

    @Override
    public String toString() {
        return String.format("%s [%s]", deviceName, deviceId);
    }
}