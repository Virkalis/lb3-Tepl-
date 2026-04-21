package decorators;

import devices.TimeDevice;
import timeserver.TimeTickEvent;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Декоратор для добавления поддержки часовых поясов
 */
public class TimeZoneDecorator extends TimeDeviceDecorator {

    private final ZoneId timeZone;
    private final DateTimeFormatter formatter;

    public TimeZoneDecorator(TimeDevice decoratedDevice, String timeZoneId) {
        super(decoratedDevice);
        this.timeZone = ZoneId.of(timeZoneId);
        this.formatter = DateTimeFormatter.ofPattern("HH:mm:ss z");
    }

    public TimeZoneDecorator(TimeDevice decoratedDevice, int offsetHours) {
        super(decoratedDevice);
        String zoneId = offsetHours >= 0 ?
                String.format("GMT+%d", offsetHours) :
                String.format("GMT%d", offsetHours);
        this.timeZone = ZoneId.of(zoneId);
        this.formatter = DateTimeFormatter.ofPattern("HH:mm:ss z");
    }

    @Override
    protected void performDecoratorAction(TimeTickEvent event) {
        // Преобразуем время в указанный часовой пояс
        ZonedDateTime zonedTime = event.getCurrentTime()
                .atZone(ZoneId.systemDefault())
                .withZoneSameInstant(timeZone);

        // Выводим время в часовом поясе каждую минуту
        if (event.getSecond() == 0) {
            String timeStr = zonedTime.format(formatter);
            System.out.println(decoratedDevice.getDeviceName() +
                    " (часовой пояс): " + timeStr);
        }
    }

    @Override
    public String getStatus() {
        return super.getStatus() +
                String.format(" [Часовой пояс: %s]", timeZone.getId());
    }

    public ZoneId getTimeZone() {
        return timeZone;
    }
}