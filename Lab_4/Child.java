package Lab_4;

class PassengerCar extends AbstractCar {
    private final String bodyType;

    public PassengerCar(String markName, String color, Engine engine, String gosNum, String bodyType) {
        super(markName, color, engine, 4, gosNum);
        this.bodyType = bodyType;
    }

    @Override
    protected boolean isValidGosNum(String num) {
        return num.matches("^[АВЕКМНОРСТУХ] \\d{3} [АВЕКМНОРСТУХ]{2} \\d{2,3} RUS$");
    }
}

class Truck extends AbstractCar {
    private final double loadCapacity;

    public Truck(String markName, String color, Engine engine, int countWheel, String gosNum, double loadCapacity) {
        super(markName, color, engine, countWheel, gosNum);
        this.loadCapacity = loadCapacity;
    }

    @Override
    protected boolean isValidGosNum(String num) {
        return num.matches("^[АВЕКМНОРСТУХ] \\d{3} [АВЕКМНОРСТУХ]{2} \\d{2,3} RUS$");
    }
}

final class Bus extends AbstractCar {
    private final int seatsCount;
    public Bus(String markName, String color, Engine engine, int countWheel, String gosNum, int seatsCount) {
        super(markName, color, engine, countWheel, gosNum);
        this.seatsCount = seatsCount;
    }

    @Override
    protected boolean isValidGosNum(String num) {
        return num.matches("^[АВЕКМНОРСТУХ] \\d{3} [АВЕКМНОРСТУХ]{2} \\d{2,3} RUS$");
    }
}

class SpecialCar extends AbstractCar {
    private final String serviceName;

    public SpecialCar(String markName, String color, Engine engine, int countWheel, String gosNum, String serviceName) {
        super(markName, color, engine, countWheel, gosNum);
        this.serviceName = serviceName;
    }

    @Override
    protected boolean isValidGosNum(String num) {
        return num.matches("^[АВЕКМНОРСТУХ] \\d{4} \\d{2,3} RUS$");
    }
}
