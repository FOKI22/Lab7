/**
 * Клас Situation описує ситуацію з назвою, описом, рівнем складності та ознакою критичності.
 * Його можна використовувати для зберігання та обробки базової інформації про певну ситуацію.
 */
public class Situation {

    /**
     * Назва ситуації.
     */
    private String title;

    /**
     * Опис ситуації.
     */
    private String description;

    /**
     * Рівень складності ситуації.
     */
    private int difficultyLevel;

    /**
     * Показує, чи є ситуація критичною.
     */
    private boolean isCritical;

    /**
     * Конструктор без параметрів.
     */
    public Situation() {
    }

    /**
     * Конструктор з параметрами для ініціалізації всіх полів.
     *
     * @param title назва ситуації
     * @param description опис ситуації
     * @param difficultyLevel рівень складності ситуації
     * @param isCritical ознака критичності ситуації
     */
    public Situation(String title, String description, int difficultyLevel, boolean isCritical) {
        this.title = title;
        this.description = description;
        this.difficultyLevel = difficultyLevel;
        this.isCritical = isCritical;
    }

    /**
     * Повертає назву ситуації.
     *
     * @return назва ситуації
     */
    public String getTitle() {
        return title;
    }

    /**
     * Встановлює назву ситуації.
     *
     * @param title назва ситуації
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Повертає опис ситуації.
     *
     * @return опис ситуації
     */
    public String getDescription() {
        return description;
    }

    /**
     * Встановлює опис ситуації.
     *
     * @param description опис ситуації
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Повертає рівень складності ситуації.
     *
     * @return рівень складності ситуації
     */
    public int getDifficultyLevel() {
        return difficultyLevel;
    }

    /**
     * Встановлює рівень складності ситуації.
     *
     * @param difficultyLevel рівень складності ситуації
     */
    public void setDifficultyLevel(int difficultyLevel) {
        this.difficultyLevel = difficultyLevel;
    }

    /**
     * Повертає ознаку критичності ситуації.
     *
     * @return true, якщо ситуація критична, інакше false
     */
    public boolean isCritical() {
        return isCritical;
    }

    /**
     * Встановлює ознаку критичності ситуації.
     *
     * @param critical true, якщо ситуація критична, інакше false
     */
    public void setCritical(boolean critical) {
        isCritical = critical;
    }
}
