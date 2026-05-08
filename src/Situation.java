/**
 * Клас Situation описує ситуацію з назвою, описом,
 * рівнем складності та ознакою критичності.
 */
public class Situation {

    // private, тому що назва ситуації не повинна змінюватися напряму з інших класів
    private String title;

    // private, тому що опис повинен змінюватися тільки через методи класу
    private String description;

    // private, тому що рівень складності потрібно контролювати через методи
    private int difficultyLevel;

    // private, тому що стан критичності не повинен змінюватися напряму
    private boolean isCritical;

    // public, тому що конструктор має бути доступний для створення об'єктів
    public Situation() {
    }

    // public, тому що конструктор використовується для ініціалізації об'єкта
    public Situation(String title, String description, int difficultyLevel, boolean isCritical) {
        this.title = title;
        this.description = description;
        this.difficultyLevel = difficultyLevel;
        this.isCritical = isCritical;
    }

    // public, тому що метод повинен бути доступний з інших класів
    public String getTitle() {
        return title;
    }

    // public, тому що метод дозволяє безпечно змінювати значення поля
    public void setTitle(String title) {
        this.title = title;
    }

    // public, тому що метод використовується для отримання опису
    public String getDescription() {
        return description;
    }

    // public, тому що метод дозволяє змінювати опис контрольовано
    public void setDescription(String description) {
        this.description = description;
    }

    // public, тому що метод використовується для отримання рівня складності
    public int getDifficultyLevel() {
        return difficultyLevel;
    }

    // public, тому що метод дозволяє змінювати рівень складності
    public void setDifficultyLevel(int difficultyLevel) {
        this.difficultyLevel = difficultyLevel;
    }

    // public, тому що метод використовується для перевірки критичності ситуації
    public boolean isCritical() {
        return isCritical;
    }

    // public, тому що метод дозволяє змінювати стан критичності
    public void setCritical(boolean critical) {
        isCritical = critical;
    }
}