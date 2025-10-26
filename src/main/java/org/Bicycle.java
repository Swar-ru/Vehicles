package org;

public final class Bicycle extends AbstractTransport {
    private final int gears;
    private final String frameMaterial;

    public Bicycle(String name, int maxSpeed, int gears, String frameMaterial) {
        super(name, TransportType.BICYCLE, maxSpeed);
        if (gears <= 0) {
            throw new IllegalArgumentException("Количество передач должно быть положительным");
        }
        if (frameMaterial == null || frameMaterial.trim().isEmpty()) {
            throw new IllegalArgumentException("Материал рамы не может быть пустым");
        }
        this.gears = gears;
        this.frameMaterial = frameMaterial;
    }

    @Override
    public void startEngine() {
        try {
            if (isCrashed()) {
                System.out.println("❌ Велосипед сломан! Невозможно начать движение.");
                return;
            }
            if (engineRunning) {
                System.out.println("ℹ️ Велосипед уже готов к движению!");
                return;
            }
            engineRunning = true;
            System.out.println("✅ Велосипед " + name + " готов к движению");
            System.out.println("🚴 Можно начинать крутить педали!");
        } catch (Exception e) {
            System.out.println("❌ Ошибка при подготовке велосипеда: " + e.getMessage());
            engineRunning = false;
        }
    }

    @Override
    public void stopEngine() {
        try {
            if (!engineRunning) {
                System.out.println("ℹ️ Велосипед уже остановлен!");
                return;
            }
            engineRunning = false;
            System.out.println("✅ Велосипед " + name + " остановлен");
        } catch (Exception e) {
            System.out.println("❌ Ошибка при остановке велосипеда: " + e.getMessage());
        }
    }

    @Override
    public void move() {
        try {
            if (isCrashed()) {
                System.out.println("❌ Велосипед сломан! Движение невозможно.");
                return;
            }
            if (!engineRunning) {
                System.out.println("❌ Сначала подготовьте велосипед к движению!");
                return;
            }
            System.out.println("🚴 " + name + " начал движение (педали крутятся)");
        } catch (Exception e) {
            System.out.println("❌ Ошибка при начале движения велосипеда: " + e.getMessage());
        }
    }

    @Override
    public void stop() {
        try {
            if (!engineRunning) {
                System.out.println("ℹ️ Велосипед " + name + " уже остановлен");
                return;
            }

            System.out.println("🛑 " + name + " остановился");
            engineRunning = false;
        } catch (Exception e) {
            System.out.println("❌ Ошибка при остановке велосипеда: " + e.getMessage());
        }
    }

    @Override
    public String getInfo() {
        try {
            return "🚴 Велосипед: " + name + "\n" +
                    "Тип: " + type + "\n" +
                    "Макс. скорость: " + maxSpeed + " км/ч\n" +
                    "Передачи: " + gears + " скоростей\n" +
                    "Материал рамы: " + frameMaterial + "\n" +
                    "Топливо: " + FuelType.HUMAN_POWER + "\n" +
                    "Готов к движению: " + (engineRunning ? "✅ Да" : "❌ Нет") + "\n" +
                    "Состояние: " + (isCrashed() ? "💥 СЛОМАН" : "✅ Исправен") + "\n" +
                    "Пройдено: " + String.format("%.1f", distanceTraveled) + " км";
        } catch (Exception e) {
            return "❌ Ошибка при получении информации о велосипеде: " + e.getMessage();
        }
    }
}