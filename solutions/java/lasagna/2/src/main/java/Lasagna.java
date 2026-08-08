public class Lasagna {
    public static final int EXPECTED_MINUTES_IN_OVEN = 40;
    public static final int PREP_TIME_LAYER = 2;
    // TODO: define the 'expectedMinutesInOven()' method
    public int expectedMinutesInOven() {
        return EXPECTED_MINUTES_IN_OVEN;
    }

    // TODO: define the 'remainingMinutesInOven()' method
    public int remainingMinutesInOven(int x) {
        return (expectedMinutesInOven() - x);
    }

    // TODO: define the 'preparationTimeInMinutes()' method

    public int preparationTimeInMinutes(int layers) {
        return PREP_TIME_LAYER*layers;
    }

    // TODO: define the 'totalTimeInMinutes()' method
    public int totalTimeInMinutes(int layers, int x) {
        return (preparationTimeInMinutes(layers) + x);
    }
}
