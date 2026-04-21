package decorators;

import devices.TimeDevice;
import timeserver.TimeTickEvent;

/**
 * Абстрактный декоратор для устройств времени
 * Реализует паттерн Декоратор
 */
public abstract class TimeDeviceDecorator extends TimeDevice {

    protected final TimeDevice decoratedDevice;

    public TimeDeviceDecorator(TimeDevice decoratedDevice) {
        super(decoratedDevice.getObserverId(), decoratedDevice.getDeviceName());
        this.decoratedDevice = decoratedDevice;
    }

    @Override
    public void onTimeTick(TimeTickEvent event) {
        decoratedDevice.onTimeTick(event);
        performDecoratorAction(event);
    }

    /**
     * Дополнительное действие, выполняемое декоратором
     */
    protected abstract void performDecoratorAction(TimeTickEvent event);

    @Override
    public String getStatus() {
        return decoratedDevice.getStatus();
    }
}