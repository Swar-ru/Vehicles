package org;

public abstract class AbstractTransport implements ITransport {
    protected String name;
    protected TransportType type;
    protected int maxSpeed;
    protected boolean engineRunning;
    protected boolean crashed;
    protected double distanceTraveled;
    protected double currentAltitude; // Для самолета

    protected AbstractTransport(String name, TransportType type, int maxSpeed) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Название транспорта не может быть пустым");
        }
        if (type == null) {
            throw new IllegalArgumentException("Тип транспорта не может быть null");
        }
        if (maxSpeed <= 0) {
            throw new IllegalArgumentException("Максимальная скорость должна быть положительной");
        }

        this.name = name;
        this.type = type;
        this.maxSpeed = maxSpeed;
        this.engineRunning = false;
        this.crashed = false;
        this.distanceTraveled = 0.0;
        this.currentAltitude = 0.0;
    }

    @Override
    public String getName() {
        try {
            return name;
        } catch (Exception e) {
            System.out.println("❌ Ошибка при получении названия транспорта: " + e.getMessage());
            return "Неизвестный транспорт";
        }
    }

    @Override
    public TransportType getType() {
        try {
            return type;
        } catch (Exception e) {
            System.out.println("❌ Ошибка при получении типа транспорта: " + e.getMessage());
            return null;
        }
    }

    @Override
    public int getMaxSpeed() {
        try {
            return maxSpeed;
        } catch (Exception e) {
            System.out.println("❌ Ошибка при получении максимальной скорости: " + e.getMessage());
            return 0;
        }
    }

    @Override
    public boolean isEngineRunning() {
        return engineRunning;
    }

    @Override
    public boolean isCrashed() {
        return crashed;
    }

    @Override
    public double getDistanceTraveled() {
        try {
            return distanceTraveled;
        } catch (Exception e) {
            System.out.println("❌ Ошибка при получении пройденного расстояния: " + e.getMessage());
            return 0.0;
        }
    }

    @Override
    public void updateDistance(double distance) {
        try {
            if (distance < 0) {
                throw new IllegalArgumentException("Расстояние не может быть отрицательным");
            }
            this.distanceTraveled += distance;
        } catch (Exception e) {
            System.out.println("❌ Ошибка при обновлении расстояния: " + e.getMessage());
        }
    }

    // Метод для самолета
    public double getCurrentAltitude() {
        try {
            return currentAltitude;
        } catch (Exception e) {
            System.out.println("❌ Ошибка при получении высоты: " + e.getMessage());
            return 0.0;
        }
    }

    // Метод для обновления высоты (для самолета)
    public void updateAltitude(double altitudeChange) {
        try {
            this.currentAltitude = Math.max(this.currentAltitude + altitudeChange, 0);
            // Проверка на превышение максимальной высоты
            if (this.currentAltitude > 12000) { // 12 км - максимальная высота
                System.out.println("⚠️  Достигнута максимальная высота!");
                this.currentAltitude = 12000;
            }
        } catch (Exception e) {
            System.out.println("❌ Ошибка при обновлении высоты: " + e.getMessage());
        }
    }

    @Override
    public abstract void startEngine();

    @Override
    public abstract void stopEngine();

    @Override
    public abstract void move();

    @Override
    public abstract void stop();

    @Override
    public abstract String getInfo();
}