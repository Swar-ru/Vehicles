package org;

public final class Ship extends AbstractTransport {
    private final CombustionEngine engine;
    private final double displacement;
    private final int decks;

    public Ship(String name, int maxSpeed, CombustionEngine engine, double displacement, int decks) {
        super(name, TransportType.SHIP, maxSpeed);
        if (engine == null) {
            throw new IllegalArgumentException("Двигатель не может быть null");
        }
        if (displacement <= 0) {
            throw new IllegalArgumentException("Водоизмещение должно быть положительным");
        }
        if (decks <= 0) {
            throw new IllegalArgumentException("Количество палуб должно быть положительным");
        }
        this.engine = engine;
        this.displacement = displacement;
        this.decks = decks;
    }

    @Override
    public void startEngine() {
        try {
            if (isCrashed()) {
                System.out.println("❌ Корабль поврежден! Двигатель не запускается.");
                return;
            }
            engine.start();
            engineRunning = true;
            System.out.println("✅ Двигатель корабля " + name + " запущен");
        } catch (Exception e) {
            System.out.println("❌ Ошибка при запуске двигателя корабля: " + e.getMessage());
            engineRunning = false;
        }
    }

    @Override
    public void stopEngine() {
        try {
            if (!engineRunning) {
                System.out.println("ℹ️ Двигатель корабля уже остановлен");
                return;
            }
            engine.stop();
            engineRunning = false;
            System.out.println("✅ Двигатель корабля " + name + " остановлен");
        } catch (Exception e) {
            System.out.println("❌ Ошибка при остановке двигателя корабля: " + e.getMessage());
        }
    }

    @Override
    public void move() {
        try {
            if (isCrashed()) {
                System.out.println("❌ Корабль поврежден! Движение невозможно.");
                return;
            }
            if (!engineRunning) {
                System.out.println("❌ Сначала запустите двигатель!");
                return;
            }
            System.out.println("🚢 " + name + " отплывает");
        } catch (Exception e) {
            System.out.println("❌ Ошибка при начале движения корабля: " + e.getMessage());
        }
    }

    @Override
    public void stop() {
        try {
            System.out.println("🛑 " + name + " пришвартовался");
        } catch (Exception e) {
            System.out.println("❌ Ошибка при остановке корабля: " + e.getMessage());
        }
    }

    @Override
    public String getInfo() {
        try {
            return "🚢 Корабль: " + name + "\n" +
                    "Тип: " + type + "\n" +
                    "Макс. скорость: " + maxSpeed + " узлов\n" +
                    "Двигатель: " + engine.getModel() + " (" + engine.getPower() + " л.с.)\n" +
                    "Топливо: " + engine.getFuelType() + "\n" +
                    "Водоизмещение: " + displacement + " тонн\n" +
                    "Палубы: " + decks + "\n" +
                    "Двигатель работает: " + (engineRunning ? "✅ Да" : "❌ Нет") + "\n" +
                    "Состояние: " + (isCrashed() ? "💥 ПОВРЕЖДЕН" : "✅ Исправен") + "\n" +
                    "Пройдено: " + String.format("%.1f", distanceTraveled) + " морских миль";
        } catch (Exception e) {
            return "❌ Ошибка при получении информации о корабле: " + e.getMessage();
        }
    }
}