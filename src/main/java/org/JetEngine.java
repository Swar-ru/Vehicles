package org;

public class JetEngine extends Engine {
    private boolean isRunning;
    private final double thrust;
    private final int bypassRatio;

    public JetEngine(String model, double power, double thrust, int bypassRatio) {
        super(model, power, FuelType.JET_FUEL);
        if (thrust <= 0) {
            throw new IllegalArgumentException("Тяга двигателя должна быть положительной");
        }
        if (bypassRatio < 0) {
            throw new IllegalArgumentException("Степень двухконтурности не может быть отрицательной");
        }
        this.thrust = thrust;
        this.bypassRatio = bypassRatio;
        this.isRunning = false;
    }

    @Override
    public void start() {
        try {
            if (isRunning) {
                System.out.println("ℹ️ Реактивный двигатель " + model + " уже запущен");
                return;
            }

            System.out.println("✈️ Запуск реактивного двигателя " + model + "...");
            // Симуляция сложного процесса запуска реактивного двигателя
            for (int i = 0; i < 3; i++) {
                System.out.println("⚡ Прогрев турбины... этап " + (i + 1));
                Thread.sleep(800);
            }
            isRunning = true;
            System.out.println("✅ Реактивный двигатель " + model + " запущен и готов к работе");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("⚠️ Запуск реактивного двигателя прерван");
        } catch (Exception e) {
            System.out.println("❌ Ошибка при запуске реактивного двигателя " + model + ": " + e.getMessage());
            isRunning = false;
        }
    }

    @Override
    public void stop() {
        try {
            if (!isRunning) {
                System.out.println("ℹ️ Реактивный двигатель " + model + " уже остановлен");
                return;
            }

            System.out.println("✈️ Остановка реактивного двигателя " + model + "...");
            // Симуляция процесса остановки с охлаждением
            for (int i = 0; i < 2; i++) {
                System.out.println("❄️ Охлаждение турбины... этап " + (i + 1));
                Thread.sleep(1000);
            }
            isRunning = false;
            System.out.println("✅ Реактивный двигатель " + model + " полностью остановлен");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("⚠️ Остановка реактивного двигателя прервана");
        } catch (Exception e) {
            System.out.println("❌ Ошибка при остановке реактивного двигателя " + model + ": " + e.getMessage());
        }
    }

    @Override
    protected boolean isRunning() {
        return isRunning;
    }

    public double getThrust() {
        try {
            return thrust;
        } catch (Exception e) {
            System.out.println("❌ Ошибка при получении тяги двигателя: " + e.getMessage());
            return 0.0;
        }
    }

    public int getBypassRatio() {
        try {
            return bypassRatio;
        } catch (Exception e) {
            System.out.println("❌ Ошибка при получении степени двухконтурности: " + e.getMessage());
            return 0;
        }
    }

    public String getEngineInfo() {
        try {
            return "Реактивный двигатель " + model + " (" + power + " л.с., " +
                    "тяга: " + thrust + " kN, степень двухконтурности: " + bypassRatio + ")";
        } catch (Exception e) {
            return "❌ Ошибка при получении информации о реактивном двигателе: " + e.getMessage();
        }
    }
}