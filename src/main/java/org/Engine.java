package org;

public abstract class Engine implements IEngine {
    protected String model;
    protected double power;
    protected FuelType fuelType;

    protected Engine(String model, double power, FuelType fuelType) {
        if (model == null || model.trim().isEmpty()) {
            throw new IllegalArgumentException("Модель двигателя не может быть пустой");
        }
        if (power <= 0) {
            throw new IllegalArgumentException("Мощность двигателя должна быть положительной");
        }
        if (fuelType == null) {
            throw new IllegalArgumentException("Тип топлива не может быть null");
        }

        this.model = model;
        this.power = power;
        this.fuelType = fuelType;
    }

    @Override
    public String getModel() {
        try {
            return model;
        } catch (Exception e) {
            System.out.println("❌ Ошибка при получении модели двигателя: " + e.getMessage());
            return "Неизвестная модель";
        }
    }

    @Override
    public double getPower() {
        try {
            return power;
        } catch (Exception e) {
            System.out.println("❌ Ошибка при получении мощности двигателя: " + e.getMessage());
            return 0.0;
        }
    }

    @Override
    public FuelType getFuelType() {
        try {
            return fuelType;
        } catch (Exception e) {
            System.out.println("❌ Ошибка при получении типа топлива: " + e.getMessage());
            return FuelType.UNKNOWN;
        }
    }

    @Override
    public abstract void start();

    @Override
    public abstract void stop();

    // Защищенный метод для проверки состояния перед операциями
    protected void validateEngineState(boolean shouldBeRunning, String operation) {
        if (shouldBeRunning && !isRunning()) {
            throw new IllegalStateException("Двигатель должен быть запущен для операции: " + operation);
        }
        if (!shouldBeRunning && isRunning()) {
            throw new IllegalStateException("Двигатель должен быть остановлен для операции: " + operation);
        }
    }

    // Вспомогательный метод для проверки состояния двигателя
    protected boolean isRunning() {
        // Базовая реализация, может быть переопределена в подклассах
        return false;
    }
}