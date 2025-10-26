package org;

public final class Car extends AbstractTransport {
    private final CombustionEngine engine;
    private final int doors;
    private final String color;

    public Car(String name, int maxSpeed, CombustionEngine engine, int doors, String color) {
        super(name, TransportType.CAR, maxSpeed);
        if (engine == null) {
            throw new IllegalArgumentException("Двигатель не может быть null");
        }
        if (doors <= 0) {
            throw new IllegalArgumentException("Количество дверей должно быть положительным");
        }
        if (color == null || color.trim().isEmpty()) {
            throw new IllegalArgumentException("Цвет не может быть пустым");
        }
        this.engine = engine;
        this.doors = doors;
        this.color = color;
    }

    @Override
    public void startEngine() {
        try {
            if (isCrashed()) {
                System.out.println("❌ Автомобиль разбит! Двигатель не запускается.");
                return;
            }
            engine.start();
            engineRunning = true;
            System.out.println("✅ Двигатель автомобиля " + name + " запущен");
        } catch (Exception e) {
            System.out.println("❌ Ошибка при запуске двигателя автомобиля: " + e.getMessage());
            engineRunning = false;
        }
    }

    @Override
    public void stopEngine() {
        try {
            if (!engineRunning) {
                System.out.println("ℹ️ Двигатель автомобиля уже остановлен");
                return;
            }
            engine.stop();
            engineRunning = false;
            System.out.println("✅ Двигатель автомобиля " + name + " остановлен");
        } catch (Exception e) {
            System.out.println("❌ Ошибка при остановке двигателя автомобиля: " + e.getMessage());
        }
    }

    @Override
    public void move() {
        try {
            if (isCrashed()) {
                System.out.println("❌ Автомобиль разбит! Движение невозможно.");
                return;
            }
            if (!engineRunning) {
                System.out.println("❌ Сначала запустите двигатель!");
                return;
            }
            System.out.println("🚗 " + name + " начал движение");
        } catch (Exception e) {
            System.out.println("❌ Ошибка при начале движения автомобиля: " + e.getMessage());
        }
    }

    @Override
    public void stop() {
        try {
            System.out.println("🛑 " + name + " остановился");
        } catch (Exception e) {
            System.out.println("❌ Ошибка при остановке автомобиля: " + e.getMessage());
        }
    }

    @Override
    public String getInfo() {
        try {
            return "🚗 Автомобиль: " + name + "\n" +
                    "Тип: " + type + "\n" +
                    "Макс. скорость: " + maxSpeed + " км/ч\n" +
                    "Двигатель: " + engine.getModel() + " (" + engine.getPower() + " л.с.)\n" +
                    "Топливо: " + engine.getFuelType() + "\n" +
                    "Двери: " + doors + "\n" +
                    "Цвет: " + color + "\n" +
                    "Двигатель работает: " + (engineRunning ? "✅ Да" : "❌ Нет") + "\n" +
                    "Состояние: " + (isCrashed() ? "💥 РАЗБИТ" : "✅ Исправен") + "\n" +
                    "Пройдено: " + String.format("%.1f", distanceTraveled) + " км";
        } catch (Exception e) {
            return "❌ Ошибка при получении информации об автомобиле: " + e.getMessage();
        }
    }
}