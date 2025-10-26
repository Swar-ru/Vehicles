package org;

public enum FuelType {
    GASOLINE("Бензин"),
    DIESEL("Дизельное топливо"),
    ELECTRIC("Электричество"),
    JET_FUEL("Авиационное топливо"),
    HUMAN_POWER("Мускульная сила"),
    UNKNOWN("Неизвестный тип топлива");

    private final String description;

    FuelType(String description) {
        this.description = description;
    }

    public String getDescription() {
        try {
            return description;
        } catch (Exception e) {
            return "Ошибка при получении описания топлива";
        }
    }

    @Override
    public String toString() {
        return getDescription();
    }
}