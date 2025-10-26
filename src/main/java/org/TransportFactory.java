package org;

public class TransportFactory {

    public static ITransport createTransport(TransportType type) {
        try {
            switch (type) {
                case CAR:
                    CombustionEngine carEngine = new CombustionEngine("V6 Turbo", 300, FuelType.GASOLINE, 8.5);
                    return new Car("Toyota Camry", 220, carEngine, 4, "Красный");

                case MOTORCYCLE:
                    CombustionEngine bikeEngine = new CombustionEngine("Parallel Twin", 80, FuelType.GASOLINE, 4.2);
                    return new Motorcycle("Yamaha MT-07", 180, bikeEngine, "Стритфайтер");

                case AIRPLANE:
                    JetEngine[] jetEngines = {
                            new JetEngine("Trent 1000", 35000, 350, 10),
                            new JetEngine("Trent 1000", 35000, 350, 10)
                    };
                    return new Airplane("Boeing 787 Dreamliner", 903, jetEngines, 60, 242);

                case SHIP:
                    CombustionEngine shipEngine = new CombustionEngine("Wärtsilä 14", 21600, FuelType.DIESEL, 250);
                    return new Ship("Queen Mary 2", 30, shipEngine, 76000, 12);

                case BICYCLE:
                    return new Bicycle("Trek Domane", 45, 22, "Карбон");

                default:
                    throw new IllegalArgumentException("Неизвестный тип транспорта: " + type);
            }
        } catch (Exception e) {
            System.out.println("❌ Ошибка при создании транспорта типа " + type + ": " + e.getMessage());
            // Возвращаем базовый транспорт по умолчанию
            return createDefaultTransport();
        }
    }

    private static ITransport createDefaultTransport() {
        try {
            CombustionEngine defaultEngine = new CombustionEngine("Default Engine", 100, FuelType.GASOLINE, 7.0);
            return new Car("Аварийный транспорт", 120, defaultEngine, 4, "Белый");
        } catch (Exception e) {
            System.out.println("❌ Критическая ошибка: не удалось создать аварийный транспорт");
            throw new RuntimeException("Система не может создать транспорт", e);
        }
    }
}