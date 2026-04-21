package animations;

import timeserver.TimeTickEvent;

public class AnalogAnimation implements ClockAnimation {

    private double hourAngle;
    private double minuteAngle;
    private double secondAngle;

    public AnalogAnimation() {
        this.hourAngle = 0;
        this.minuteAngle = 0;
        this.secondAngle = 0;
    }

    @Override
    public void update(TimeTickEvent event) {
        int hour = event.getHour() % 12;
        int minute = event.getMinute();
        int second = event.getSecond();

        secondAngle = second * 6;
        minuteAngle = minute * 6 + second * 0.1;
        hourAngle = hour * 30 + minute * 0.5;
    }

    @Override
    public void render() {
        System.out.println("[Аналоговые часы]:");
        System.out.printf("   Часовая стрелка: %.1f градусов\n", hourAngle);
        System.out.printf("   Минутная стрелка: %.1f градусов\n", minuteAngle);
        System.out.printf("   Секундная стрелка: %.1f градусов\n", secondAngle);
    }

    @Override
    public String getDescription() {
        return "Аналоговая анимация часов со стрелками";
    }

    public double getHourAngle() {
        return hourAngle;
    }

    public double getMinuteAngle() {
        return minuteAngle;
    }

    public double getSecondAngle() {
        return secondAngle;
    }
}