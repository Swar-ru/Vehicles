package org;

public enum TransportType {
    CAR("Автомобиль"),
    MOTORCYCLE("Мотоцикл"),
    AIRPLANE("Самолет"),
    SHIP("Корабль"),
    BICYCLE("Велосипед");

    private final String description;

    TransportType(String description) {
        this.description = description;
    }

    public String getDescription() {
        try {
            return description;
        } catch (Exception e) {
            return "Ошибка при получении описания типа транспорта";
        }
    }

    @Override
    public String toString() {
        return getDescription();
    }
}