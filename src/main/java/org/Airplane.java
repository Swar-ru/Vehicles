package org;

public final class Airplane extends AbstractTransport {
    private final JetEngine[] engines;
    private final int wingspan;
    private final int capacity;
    private final double maxAltitude;
    private final double descentRate;
    private Thread descentThread;
    private boolean isDescending;

    public Airplane(String name, int maxSpeed, JetEngine[] engines, int wingspan, int capacity) {
        super(name, TransportType.AIRPLANE, maxSpeed);
        if (engines == null || engines.length == 0) {
            throw new IllegalArgumentException("Самолет должен иметь хотя бы один двигатель");
        }
        for (JetEngine engine : engines) {
            if (engine == null) {
                throw new IllegalArgumentException("Двигатель не может быть null");
            }
        }
        if (wingspan <= 0) {
            throw new IllegalArgumentException("Размах крыльев должен быть положительным");
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("Вместимость должна быть положительной");
        }

        this.engines = engines;
        this.wingspan = wingspan;
        this.capacity = capacity;
        this.maxAltitude = 12000;
        this.descentRate = 30;
        this.isDescending = false;
    }

    @Override
    public void stopEngine() {
        try {
            if (!engineRunning) {
                System.out.println("ℹ️ Двигатели уже остановлены!");
                return;
            }

            for (JetEngine engine : engines) {
                engine.stop();
            }
            engineRunning = false;
            System.out.println("✅ Двигатели самолета " + name + " остановлены");

            if (currentAltitude > 0 && !crashed) {
                System.out.println("⚠️  ВНИМАНИЕ: Двигатели остановлены на высоте!");
                System.out.println("⚠️  Самолет начинает аварийное снижение!");
                System.out.println("⚠️  Немедленно запустите двигатели!");
                startEmergencyDescent(); // Новый метод для аварийного снижения
            }
        } catch (Exception e) {
            System.out.println("❌ Ошибка при остановке двигателей самолета: " + e.getMessage());
        }
    }

    @Override
    public void startEngine() {
        try {
            if (crashed) {
                System.out.println("❌ Самолет разбит! Двигатели не запускаются.");
                return;
            }

            stopDescent();

            for (JetEngine engine : engines) {
                engine.start();
            }
            engineRunning = true;
            System.out.println("✅ Двигатели самолета " + name + " запущены");

            if (currentAltitude > 0) {
                System.out.println("✈️ Высота: " + String.format("%.0f", currentAltitude) + " м");
            }
        } catch (Exception e) {
            System.out.println("❌ Ошибка при запуске двигателей самолета: " + e.getMessage());
            engineRunning = false;
        }
    }

    // Аварийное снижение при остановленных двигателях
    private void startEmergencyDescent() {
        try {
            if (currentAltitude <= 0) {
                System.out.println("ℹ️ Самолет уже на земле!");
                return;
            }

            System.out.println("🆘 АВАРИЙНОЕ СНИЖЕНИЕ! Двигатели остановлены!");
            System.out.println("✈️ Текущая высота: " + String.format("%.0f", currentAltitude) + " м");

            descentThread = new Thread(() -> {
                try {
                    while (currentAltitude > 0 && !crashed && !Thread.currentThread().isInterrupted()) {
                        Thread.sleep(1000);
                        // При аварийном снижении скорость больше
                        currentAltitude = Math.max(currentAltitude - 50, 0);
                        System.out.printf("🆘 АВАРИЙНОЕ СНИЖЕНИЕ: %.0f м%n", currentAltitude);

                        // Проверка на катастрофу
                        if (currentAltitude > 0 && currentAltitude < 1000 && !engineRunning) {
                            double crashChance = Math.random();
                            if (crashChance > 0.7) { // 30% шанс катастрофы
                                crash();
                                break;
                            }
                        }

                        if (currentAltitude <= 500 && currentAltitude > 0) {
                            System.out.println("✈️ Достигнута высота для посадки!");
                            System.out.println("✈️ НЕОБХОДИМО запустить двигатели!");
                        }

                        if (currentAltitude == 0) {
                            if (!engineRunning) {
                                crash(); // Падение при посадке без двигателей
                            } else {
                                System.out.println("✈️ Самолет приземлился!");
                            }
                            break;
                        }
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.out.println("⚠️ Снижение прервано");
                } catch (Exception e) {
                    System.out.println("❌ Ошибка при аварийном снижении: " + e.getMessage());
                }
            });

            descentThread.start();
            isDescending = true;

        } catch (Exception e) {
            System.out.println("❌ Ошибка при начале аварийного снижения: " + e.getMessage());
        }
    }

    // Обычное снижение с работающими двигателями
    public void startDescent() {
        try {
            if (currentAltitude <= 0) {
                System.out.println("ℹ️ Самолет уже на земле!");
                return;
            }

            // Убрали проверку на работающие двигатели для обычного снижения
            System.out.println("✈️ Начинаем снижение для посадки...");
            System.out.println("✈️ Текущая высота: " + String.format("%.0f", currentAltitude) + " м");

            descentThread = new Thread(() -> {
                try {
                    while (currentAltitude > 0 && !crashed && !Thread.currentThread().isInterrupted()) {
                        Thread.sleep(1000);
                        // Обычное снижение - медленнее
                        double descentSpeed = engineRunning ? 20 : 30; // Быстрее без двигателей
                        currentAltitude = Math.max(currentAltitude - descentSpeed, 0);

                        if (engineRunning) {
                            System.out.printf("✈️ СНИЖЕНИЕ: %.0f м%n", currentAltitude);
                        } else {
                            System.out.printf("🆘 АВАРИЙНОЕ СНИЖЕНИЕ: %.0f м%n", currentAltitude);
                        }

                        if (currentAltitude <= 500 && currentAltitude > 0) {
                            System.out.println("✈️ Достигнута высота для посадки!");
                            if (!engineRunning) {
                                System.out.println("🆘 ОПАСНОСТЬ! Двигатели не работают!");
                            } else {
                                System.out.println("✈️ Можете выполнить посадку (опция 3)");
                            }
                        }

                        if (currentAltitude == 0) {
                            if (!engineRunning) {
                                crash(); // Падение при посадке без двигателей
                            } else {
                                System.out.println("✈️ Самолет приземлился!");
                            }
                            break;
                        }
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.out.println("⚠️ Снижение прервано");
                } catch (Exception e) {
                    System.out.println("❌ Ошибка при снижении: " + e.getMessage());
                }
            });

            descentThread.start();
            isDescending = true;

        } catch (Exception e) {
            System.out.println("❌ Ошибка при начале снижения: " + e.getMessage());
        }
    }

    private void stopDescent() {
        try {
            isDescending = false;
            if (descentThread != null) {
                descentThread.interrupt();
                try {
                    descentThread.join(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.out.println("⚠️ Прерывание при остановке снижения");
                }
            }
        } catch (Exception e) {
            System.out.println("❌ Ошибка при остановке снижения: " + e.getMessage());
        }
    }

    @Override
    public void move() {
        try {
            if (crashed) {
                System.out.println("❌ Самолет разбит! Движение невозможно.");
                return;
            }

            if (!engineRunning) {
                System.out.println("❌ Сначала запустите двигатели!");
                return;
            }

            stopDescent();

            if (currentAltitude == 0) {
                System.out.println("✈️ " + name + " взлетает");
                currentAltitude = 100;
            } else {
                System.out.println("✈️ " + name + " продолжает полет на высоте " +
                        String.format("%.0f", currentAltitude) + " м");
            }
        } catch (Exception e) {
            System.out.println("❌ Ошибка при начале движения самолета: " + e.getMessage());
        }
    }

    @Override
    public void stop() {
        try {
            if (currentAltitude > 0) {
                System.out.println("❌ Самолет не может остановиться в воздухе!");
                System.out.println("❌ Сначала выполните посадку!");
                return;
            }

            if (!engineRunning) {
                System.out.println("✅ Самолет " + name + " уже полностью остановлен");
                System.out.println("✅ Двигатели выключены, самолет припаркован");
            } else {
                System.out.println("ℹ️ Самолет " + name + " находится на земле");
                System.out.println("ℹ️ Двигатели работают для руления");
                System.out.println("ℹ️ Для полной остановки остановите двигатели (опция 4)");
            }
        } catch (Exception e) {
            System.out.println("❌ Ошибка при остановке самолета: " + e.getMessage());
        }
    }

    private void crash() {
        try {
            crashed = true;
            engineRunning = false;
            isDescending = false;
            System.out.println("💥💥💥 САМОЛЕТ РАЗБИЛСЯ! 💥💥💥");
            System.out.println("💥 " + name + " упал с неба!");
            System.out.println("💥 Все системы отключены!");
            System.out.println("💥 Требуется новый самолет!");
        } catch (Exception e) {
            System.out.println("❌ Ошибка при обработке аварии: " + e.getMessage());
        }
    }

    public boolean canLand() {
        try {
            return currentAltitude <= 500 && currentAltitude > 0;
        } catch (Exception e) {
            System.out.println("❌ Ошибка при проверке возможности посадки: " + e.getMessage());
            return false;
        }
    }

    public void performLanding() {
        try {
            if (currentAltitude > 500) {
                System.out.println("❌ Невозможно выполнить посадку!");
                System.out.println("❌ Слишком высоко! Текущая высота: " +
                        String.format("%.0f", currentAltitude) + " м");
                System.out.println("❌ Используйте опцию 'Начать снижение' сначала");
                return;
            }

            if (currentAltitude > 0 && currentAltitude <= 500) {
                stopDescent();
                System.out.println("✈️ Начинаем посадку...");

                while (currentAltitude > 0 && !crashed && !Thread.currentThread().isInterrupted()) {
                    try {
                        Thread.sleep(500);
                        currentAltitude = Math.max(currentAltitude - 10, 0);
                        System.out.printf("✈️ Высота: %.0f м%n", currentAltitude);

                        // Проверка на безопасность посадки
                        if (currentAltitude < 50 && !engineRunning) {
                            double crashChance = Math.random();
                            if (crashChance > 0.5) { // 50% шанс катастрофы при низкой высоте без двигателей
                                crash();
                                break;
                            }
                        }
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        System.out.println("⚠️ Посадка прервана");
                        return;
                    }
                }

                if (!crashed) {
                    System.out.println("✅ Посадка выполнена успешно!");
                    if (engineRunning) {
                        System.out.println("✅ Двигатели работают для руления к терминалу");
                    }
                }
            } else {
                System.out.println("ℹ️ Самолет уже на земле");
            }
        } catch (Exception e) {
            System.out.println("❌ Ошибка при выполнении посадки: " + e.getMessage());
        }
    }

    @Override
    public String getInfo() {
        try {
            String status;
            if (crashed) {
                status = "💥 РАЗБИТ";
            } else if (currentAltitude > 0) {
                status = isDescending ? "📉 СНИЖАЕТСЯ" : "✈️ В ПОЛЕТЕ";
            } else {
                status = "🛬 НА ЗЕМЛЕ";
            }

            return "✈️ Самолет: " + name + "\n" +
                    "Тип: " + type + "\n" +
                    "Состояние: " + status + "\n" +
                    "Макс. скорость: " + maxSpeed + " км/ч\n" +
                    "Текущая высота: " + String.format("%.0f", currentAltitude) + " м\n" +
                    "Двигатели: " + engines.length + " x " + engines[0].getModel() + "\n" +
                    "Двигатели работают: " + (engineRunning ? "✅ Да" : "❌ Нет") + "\n" +
                    "Размах крыльев: " + wingspan + " м\n" +
                    "Вместимость: " + capacity + " пассажиров\n" +
                    "Пройдено: " + String.format("%.1f", distanceTraveled) + " км";
        } catch (Exception e) {
            return "❌ Ошибка при получении информации о самолете: " + e.getMessage();
        }
    }
}