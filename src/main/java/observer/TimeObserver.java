package observer;

import timeserver.TimeTickEvent;

/**
 * Интерфейс Наблюдателя для получения уведомлений о тиках времени
 */
public interface TimeObserver {

    /**
     * Метод, вызываемый при получении нового тика времени
     * @param event событие тика времени
     */
    void onTimeTick(TimeTickEvent event);

    /**
     * Получить идентификатор наблюдателя
     */
    String getObserverId();
}