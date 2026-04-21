package animations;

import timeserver.TimeTickEvent;

/**
 * Интерфейс анимации для часов
 */
public interface ClockAnimation {

    /**
     * Обновить анимацию на основе нового тика времени
     */
    void update(TimeTickEvent event);

    /**
     * Визуализировать анимацию
     */
    void render();

    /**
     * Получить описание анимации
     */
    String getDescription();
}