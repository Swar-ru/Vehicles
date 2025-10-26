package org;

public final class Motorcycle extends AbstractTransport {
    private final CombustionEngine engine;
    private final String style;

    public Motorcycle(String name, int maxSpeed, CombustionEngine engine, String style) {
        super(name, TransportType.MOTORCYCLE, maxSpeed);
        if (engine == null) {
            throw new IllegalArgumentException("Двигатель не может быть null");
        }
        if (style == null || style.trim().isEmpty()) {
            throw new IllegalArgumentException("Стиль не может быть пустым");
        }
        this.engine = engine;
        this.style = style;
    }

    @Override
    public void startEngine() {
        try {
            if (isCrashed()) {
                System.out.println("❌ Мотоцикл разбит! Двигатель не запускается.");
                return;
            }
            engine.start();
            engineRunning = true;
            System.out.println("✅ Двигатель мотоцикла " + name + " запущен");
        } catch (Exception e) {
            System.out.println("❌ Ошибка при запуске двигателя мотоцикла: " + e.getMessage());
            engineRunning = false;
        }
    }

    @Override
    public void stopEngine() {
        try {
            if (!engineRunning) {
                System.out.println("ℹ️ Двигатель мотоцикла уже остановлен");
                return;
            }
            engine.stop();
            engineRunning = false;
            System.out.println("✅ Двигатель мотоцикла " + name + " остановлен");
        } catch (Exception e) {
            System.out.println("❌ Ошибка при остановке двигателя мотоцикла: " + e.getMessage());
        }
    }

    @Override
    public void move() {
        try {
            if (isCrashed()) {
                System.out.println("❌ Мотоцикл разбит! Движение невозможно.");
                return;
            }
            if (!engineRunning) {
                System.out.println("❌ Сначала запустите двигатель!");
                return;
            }
            System.out.println("🏍️ " + name + " начал движение");
        } catch (Exception e) {
            System.out.println("❌ Ошибка при начале движения мотоцикла: " + e.getMessage());
        }
    }

    @Override
    public void stop() {
        try {
            System.out.println("🛑 " + name + " остановился");
        } catch (Exception e) {
            System.out.println("❌ Ошибка при остановке мотоцикла: " + e.getMessage());
        }
    }

    @Override
    public String getInfo() {
        try {
            return "🏍️ Мотоцикл: " + name + "\n" +
                    "Тип: " + type + "\n" +
                    "Макс. скорость: " + maxSpeed + " км/ч\n" +
                    "Двигатель: " + engine.getModel() + " (" + engine.getPower() + " л.с.)\n" +
                    "Стиль: " + style + "\n" +
                    "Топливо: " + engine.getFuelType() + "\n" +
                    "Двигатель работает: " + (engineRunning ? "✅ Да" : "❌ Нет") + "\n" +
                    "Состояние: " + (isCrashed() ? "💥 РАЗБИТ" : "✅ Исправен") + "\n" +
                    "Пройдено: " + String.format("%.1f", distanceTraveled) + " км";
        } catch (Exception e) {
            return "❌ Ошибка при получении информации о мотоцикле: " + e.getMessage();
        }
    }
}