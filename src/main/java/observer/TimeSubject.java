package observer;

/**
 * Интерфейс Субъекта, за которым наблюдают
 */
public interface TimeSubject {

    /**
     * Добавить наблюдателя
     * @param observer наблюдатель
     */
    void registerObserver(TimeObserver observer);

    /**
     * Удалить наблюдателя
     * @param observer наблюдатель
     */
    void removeObserver(TimeObserver observer);

    /**
     * Уведомить всех наблюдателей
     */
    void notifyObservers();
}