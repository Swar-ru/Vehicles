package org;

public class CombustionEngine extends Engine {
    private boolean isRunning;
    private final double fuelConsumption;

    public CombustionEngine(String model, double power, FuelType fuelType, double fuelConsumption) {
        super(model, power, fuelType);
        if (fuelConsumption < 0) {
            throw new IllegalArgumentException("Расход топлива не может быть отрицательным");
        }
        if (fuelType == FuelType.ELECTRIC || fuelType == FuelType.HUMAN_POWER) {
            throw new IllegalArgumentException("Двигатель внутреннего сгорания не может использовать " + fuelType);
        }
        this.fuelConsumption = fuelConsumption;
        this.isRunning = false;
    }

    @Override
    public void start() {
        try {
            if (isRunning) {
                System.out.println("ℹ️ Двигатель " + model + " уже запущен");
                return;
            }

            // Симуляция процесса запуска
            System.out.println("⛽ Запуск двигателя " + model + "...");
            Thread.sleep(1000);
            isRunning = true;
            System.out.println("✅ Двигатель " + model + " успешно запущен");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("⚠️ Запуск двигателя прерван");
        } catch (Exception e) {
            System.out.println("❌ Ошибка при запуске двигателя " + model + ": " + e.getMessage());
            isRunning = false;
        }
    }

    @Override
    public void stop() {
        try {
            if (!isRunning) {
                System.out.println("ℹ️ Двигатель " + model + " уже остановлен");
                return;
            }

            System.out.println("⛽ Остановка двигателя " + model + "...");
            Thread.sleep(500);
            isRunning = false;
            System.out.println("✅ Двигатель " + model + " успешно остановлен");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("⚠️ Остановка двигателя прервана");
        } catch (Exception e) {
            System.out.println("❌ Ошибка при остановке двигателя " + model + ": " + e.getMessage());
        }
    }

    @Override
    protected boolean isRunning() {
        return isRunning;
    }

    public double getFuelConsumption() {
        try {
            return fuelConsumption;
        } catch (Exception e) {
            System.out.println("❌ Ошибка при получении расхода топлива: " + e.getMessage());
            return 0.0;
        }
    }

    public String getEngineInfo() {
        try {
            return "Двигатель " + model + " (" + power + " л.с., " + fuelType +
                    ", расход: " + fuelConsumption + " л/100км)";
        } catch (Exception e) {
            return "❌ Ошибка при получении информации о двигателе: " + e.getMessage();
        }
    }
}