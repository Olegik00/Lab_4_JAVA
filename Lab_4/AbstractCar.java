package Lab_4;

public abstract class AbstractCar {
    private String gosNum;
    private final String markName;
    private String color;
    private Engine engine; // Заменили мощность на объект Engine (Задание 4)
    private final int countWheel;

    public AbstractCar(String markName, String color, Engine engine, int countWheel, String gosNum) {
        this.markName = markName;
        this.color = color;
        this.engine = engine;
        this.countWheel = countWheel;
        setGosNum(gosNum);
    }

    // Каждый вид авто сам определяет правило проверки номера (полиморфизм)
    protected abstract boolean isValidGosNum(String num);

    // Запрещаем наследникам переопределять базовые методы (Задание 6)
    public final String getGosNum() { return gosNum; }
    public final String getMarkName() { return markName; }
    public final String getColor() { return color; }
    public final Engine getEngine() { return engine; }
    public final int getCountWheel() { return countWheel; }

    public final void setColor(String color) {
        if (color != null && !color.isBlank()) this.color = color;
    }

    public final void setEngine(Engine engine) {
        if (engine != null) this.engine = engine;
    }

    public final void setGosNum(String gosNum) {
        if (gosNum == null) {
            this.gosNum = null;
            return;
        }
        if (isValidGosNum(gosNum)) {
            this.gosNum = gosNum;
        } else {
            System.out.println("Ошибка: недопустимый формат госномера '" + gosNum + "' для " + getClass().getSimpleName());
        }
    }

    @Override
    public String toString() {
        return String.format("%s [Марка: %s, Цвет: %s, Колёс: %d, Номер: %s, %s]",
                getClass().getSimpleName(), markName, color, countWheel,
                (gosNum != null ? gosNum : "нет"), engine);
    }
}
