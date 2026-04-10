package part5.part5_2;

record Temperature(double value, Unit unit) {
    enum Unit { CELSIUS, FAHRENHEIT, KELVIN }

    Temperature {
        double inKelvin = toKelvin(value, unit);
        if (inKelvin < 0) {
            throw new IllegalArgumentException("Температура не может быть ниже абсолютного нуля");
        }
    }

    private static double toKelvin(double val, Unit u) {
        return switch (u) {
            case CELSIUS    -> val + 273.15;
            case FAHRENHEIT -> (val - 32) * 5.0 / 9.0 + 273.15;
            case KELVIN     -> val;
        };
    }

    private double toCelsius() {
        return switch (unit) {
            case CELSIUS    -> value;
            case FAHRENHEIT -> (value - 32) * 5.0 / 9.0;
            case KELVIN     -> value - 273.15;
        };
    }

    public Temperature convertTo(Unit target) {
        double c = toCelsius();
        double converted = switch (target) {
            case CELSIUS    -> c;
            case FAHRENHEIT -> c * 9.0 / 5.0 + 32;
            case KELVIN     -> c + 273.15;
        };
        return new Temperature(converted, target);
    }

    @Override
    public String toString() {
        String suffix = switch (unit) {
            case CELSIUS    -> "°C";
            case FAHRENHEIT -> "°F";
            case KELVIN     -> "K";
        };
        return String.format("%.2f %s", value, suffix);
    }
}

enum MathOperation {
    ADD {
        public double apply(double a, double b) { return a + b; }
    },
    SUBTRACT {
        public double apply(double a, double b) { return a - b; }
    },
    MULTIPLY {
        public double apply(double a, double b) { return a * b; }
    },
    DIVIDE {
        public double apply(double a, double b) {
            if (b == 0) throw new ArithmeticException("Деление на ноль!");
            return a / b;
        }
    };

    public abstract double apply(double a, double b);
}

public class RecordEnumDemo {
    public static void main(String[] args) {
        Temperature body = new Temperature(36.6, Temperature.Unit.CELSIUS);
        System.out.println(body);
        System.out.println(body.convertTo(Temperature.Unit.FAHRENHEIT));
        System.out.println(body.convertTo(Temperature.Unit.KELVIN));

        System.out.println();

        double a = 10, b = 3;
        for (MathOperation op : MathOperation.values()) {
            System.out.printf("%s(%g, %g) = %g%n", op.name(), a, b, op.apply(a, b));
        }
    }
}
