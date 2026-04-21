package timeserver;

import observer.TimeObserver;
import observer.TimeSubject;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

public class TimeServer implements TimeSubject {

    private final List<TimeObserver> observers;
    private LocalDateTime currentTime;
    private long tickCounter;
    private Timer timer;
    private boolean isRunning;

    public TimeServer() {
        this.observers = new ArrayList<>();
        this.currentTime = LocalDateTime.now();
        this.tickCounter = 0;
        this.isRunning = false;
    }

    public void start(long tickIntervalMillis) {
        if (isRunning) {
            System.out.println("[ВНИМАНИЕ] Сервер времени уже запущен");
            return;
        }

        isRunning = true;
        timer = new Timer(true);

        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                generateTick();
            }
        }, 0, tickIntervalMillis);

        System.out.println("[ЗАПУСК] Сервер времени запущен. Интервал: " + tickIntervalMillis + " мс");
    }

    public void stop() {
        if (timer != null) {
            timer.cancel();
            timer = null;
        }
        isRunning = false;
        System.out.println("[ОСТАНОВКА] Сервер времени остановлен");
    }

    private void generateTick() {
        tickCounter++;
        currentTime = LocalDateTime.now();

        TimeTickEvent event = new TimeTickEvent(currentTime, tickCounter);
        System.out.println("[ТИК] " + event);

        notifyObservers(event);
    }

    private void notifyObservers(TimeTickEvent event) {
        for (TimeObserver observer : new ArrayList<>(observers)) {
            try {
                observer.onTimeTick(event);
            } catch (Exception e) {
                System.err.println("[ОШИБКА] Ошибка при уведомлении наблюдателя " +
                        observer.getObserverId() + ": " + e.getMessage());
            }
        }
    }

    public LocalDateTime getCurrentTime() {
        return currentTime;
    }

    public long getTickCount() {
        return tickCounter;
    }

    public boolean isRunning() {
        return isRunning;
    }

    @Override
    public void registerObserver(TimeObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
            System.out.println("[ДОБАВЛЕН] Наблюдатель: " + observer.getObserverId());
        }
    }

    @Override
    public void removeObserver(TimeObserver observer) {
        if (observers.remove(observer)) {
            System.out.println("[УДАЛЕН] Наблюдатель: " + observer.getObserverId());
        }
    }

    @Override
    public void notifyObservers() {
    }
}