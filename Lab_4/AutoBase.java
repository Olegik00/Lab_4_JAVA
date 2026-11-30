package Lab_4;

public class AutoBase {
    public enum CarState {
        ON_BASE,
        IN_TRIP,
        IN_REPAIR
    }

    private static class BaseRecord {
        AbstractCar car;
        CarState state;

        BaseRecord(AbstractCar car) {
            this.car = car;
            this.state = CarState.ON_BASE;
        }
    }

    private final BaseRecord[] records;
    private int count = 0;

    public AutoBase(int capacity) {
        this.records = new BaseRecord[capacity];
    }

    public boolean addCar(AbstractCar car) {
        if (count >= records.length) {
            System.out.println("Автобаза заполнена! Мест нет.");
            return false;
        }
        records[count++] = new BaseRecord(car);
        return true;
    }

    public boolean removeCar(int index) {
        if (index < 0 || index >= count) return false;
        for (int i = index; i < count - 1; i++) {
            records[i] = records[i + 1];
        }
        records[--count] = null;
        return true;
    }

    public void sendToTrip(int index) {
        if (isValidIndex(index) && records[index].state == CarState.ON_BASE) {
            records[index].state = CarState.IN_TRIP;
            System.out.println("Автомобиль отправлен в рейс: " + records[index].car.getMarkName());
        } else {
            System.out.println("Невозможно отправить в рейс (машина не на базе или неисправна).");
        }
    }

    public void sendToRepair(int index) {
        if (isValidIndex(index) && records[index].state != CarState.IN_REPAIR) {
            records[index].state = CarState.IN_REPAIR;
            System.out.println("Автомобиль отправлен в ремонт: " + records[index].car.getMarkName());
        }
    }

    public void returnToBase(int index) {
        if (isValidIndex(index) && records[index].state != CarState.ON_BASE) {
            records[index].state = CarState.ON_BASE;
            System.out.println("Автомобиль вернулся на базу: " + records[index].car.getMarkName());
        }
    }

    public void printOnBaseCars() {
        printByState("Исправные автомобили на базе:", CarState.ON_BASE);
    }

    public void printInTripCars() {
        printByState("Автомобили в рейсе:", CarState.IN_TRIP);
    }

    public void printInRepairCars() {
        printByState("Неисправные автомобили в ремонте:", CarState.IN_REPAIR);
    }

    private void printByState(String title, CarState targetState) {
        System.out.println("\n--- " + title + " ---");
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (records[i].state == targetState) {
                System.out.println("[" + i + "] " + records[i].car);
                found = true;
            }
        }
        if (!found) System.out.println("Список пуст.");
    }

    private boolean isValidIndex(int index) {
        return index >= 0 && index < count;
    }
}