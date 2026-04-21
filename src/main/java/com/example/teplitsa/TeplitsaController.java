package com.example.teplitsa;

import devices.Alarm;
import devices.BasicClock;
import decorators.AlarmDecorator;
import decorators.TimeZoneDecorator;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import timeserver.TimeServer;

import java.io.OutputStream;
import java.io.PrintStream;
import java.time.LocalTime;

public class TeplitsaController {

    @FXML private TextArea statusArea;
    @FXML private Label tickLabel;
    @FXML private ProgressBar progressBar;

    // Элементы для редактирования будильника
    @FXML private Spinner<Integer> hourSpinner;
    @FXML private Spinner<Integer> minuteSpinner;
    @FXML private Spinner<Integer> secondSpinner;
    @FXML private Spinner<Integer> livingHourSpinner;
    @FXML private Spinner<Integer> livingMinuteSpinner;
    @FXML private Spinner<Integer> livingSecondSpinner;
    @FXML private CheckBox alarmActiveCheckbox;
    @FXML private CheckBox livingAlarmActiveCheckbox;

    private TimeServer timeServer;
    private BasicClock kitchenClock;
    private BasicClock bedroomClock;
    private Alarm morningAlarm;
    private TimeZoneDecorator clockWithTimeZone;
    private AlarmDecorator clockWithAlarm;

    private long tickCount = 0;
    private final int maxTicks = 60;

    @FXML
    public void initialize() {
        // Настройка спиннеров
        setupSpinners();

        redirectSystemOut();
        initSystem();
        updateStatusDisplay();

        // Установка начальных значений чекбоксов
        alarmActiveCheckbox.setSelected(true);
        livingAlarmActiveCheckbox.setSelected(true);
    }

    private void setupSpinners() {
        // Спиннеры для утреннего будильника
        hourSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 23, 7));
        minuteSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 59, 30));
        secondSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 59, 0));

        // Спиннеры для будильника в гостиной
        livingHourSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 23, 8));
        livingMinuteSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 59, 0));
        livingSecondSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 59, 0));
    }

    private void initSystem() {
        statusArea.appendText("=== Запуск системы 'Теплица' ===\n\n");

        timeServer = new TimeServer();

        kitchenClock = new BasicClock("clock-1", "Кухонные часы");
        bedroomClock = new BasicClock("clock-2", "Спальня часы");

        morningAlarm = new Alarm("alarm-1", "Утренний будильник",
                LocalTime.of(7, 30, 0));

        timeServer.registerObserver(kitchenClock);
        timeServer.registerObserver(bedroomClock);
        timeServer.registerObserver(morningAlarm);

        BasicClock livingRoomClock = new BasicClock("clock-3", "Гостиная часы");
        clockWithAlarm = new AlarmDecorator(livingRoomClock, LocalTime.of(8, 0, 0));
        clockWithTimeZone = new TimeZoneDecorator(clockWithAlarm, "Europe/Moscow");

        timeServer.registerObserver(clockWithTimeZone);

        statusArea.appendText("Система инициализирована\n");
        statusArea.appendText("   - Будильник установлен на 07:30:00\n");
        statusArea.appendText("   - Гостиная часы с будильником на 08:00:00\n");
        statusArea.appendText("   - Часовой пояс: Europe/Moscow\n\n");
    }

    @FXML
    public void onUpdateAlarmTime() {
        int hour = hourSpinner.getValue();
        int minute = minuteSpinner.getValue();
        int second = secondSpinner.getValue();

        LocalTime newAlarmTime = LocalTime.of(hour, minute, second);

        // Обновляем время будильника
        morningAlarm.setAlarmTime(newAlarmTime);

        statusArea.appendText("[Настройка] Время утреннего будильника изменено на: " + newAlarmTime + "\n");
    }

    @FXML
    public void onUpdateLivingAlarmTime() {
        int hour = livingHourSpinner.getValue();
        int minute = livingMinuteSpinner.getValue();
        int second = livingSecondSpinner.getValue();

        LocalTime newAlarmTime = LocalTime.of(hour, minute, second);

        // Обновляем время будильника в гостиной
        clockWithAlarm.setAlarmTime(newAlarmTime);

        statusArea.appendText("[Настройка] Время будильника в гостиной изменено на: " + newAlarmTime + "\n");
    }

    @FXML
    public void onToggleAlarmActive() {
        boolean isActive = alarmActiveCheckbox.isSelected();
        morningAlarm.setActive(isActive);
        statusArea.appendText("[Настройка] Утренний будильник " + (isActive ? "активирован" : "деактивирован") + "\n");
    }

    @FXML
    public void onToggleLivingAlarmActive() {
        boolean isActive = livingAlarmActiveCheckbox.isSelected();
        clockWithAlarm.setActive(isActive);
        statusArea.appendText("[Настройка] Будильник в гостиной " + (isActive ? "активирован" : "деактивирован") + "\n");
    }

    @FXML
    public void onStartServer() {
        if (timeServer.isRunning()) {
            statusArea.appendText("Сервер уже запущен!\n");
            return;
        }

        statusArea.appendText("Запуск сервера времени...\n");
        timeServer.start(1000);

        new Thread(() -> {
            while (timeServer.isRunning()) {
                try {
                    Thread.sleep(100);
                    Platform.runLater(() -> {
                        tickCount = timeServer.getTickCount();
                        tickLabel.setText("Тиков: " + tickCount);
                        double progress = Math.min(1.0, tickCount / (double) maxTicks);
                        progressBar.setProgress(progress);

                        if (tickCount >= maxTicks) {
                            onStopServer();
                        }
                    });
                } catch (InterruptedException e) {
                    break;
                }
            }
        }).start();
    }

    @FXML
    public void onStopServer() {
        if (!timeServer.isRunning()) {
            statusArea.appendText("Сервер уже остановлен!\n");
            return;
        }

        statusArea.appendText("\nОстановка сервера времени...\n");
        timeServer.stop();
        updateStatusDisplay();
    }

    @FXML
    public void onRefreshStatus() {
        updateStatusDisplay();
    }

    private void updateStatusDisplay() {
        statusArea.appendText("\n=== Статус устройств ===\n");
        statusArea.appendText(kitchenClock.getStatus() + "\n");
        statusArea.appendText(bedroomClock.getStatus() + "\n");
        statusArea.appendText(morningAlarm.getStatus() + "\n");
        statusArea.appendText(clockWithTimeZone.getStatus() + "\n");
        statusArea.appendText("========================\n\n");
    }

    private void redirectSystemOut() {
        OutputStream outputStream = new OutputStream() {
            private final StringBuilder buffer = new StringBuilder();

            @Override
            public void write(int b) {
                buffer.append((char) b);
                if ((char) b == '\n') {
                    String text = buffer.toString();
                    Platform.runLater(() -> statusArea.appendText(text));
                    buffer.setLength(0);
                }
            }
        };
        PrintStream printStream = new PrintStream(outputStream, true);
        System.setOut(printStream);
    }
}