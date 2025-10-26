package org;

import java.util.Scanner;
import java.util.InputMismatchException;

public class TransportManager {
    private ITransport currentTransport;
    private final Scanner scanner;
    private boolean isMoving;
    private Thread movementThread;

    public TransportManager() {
        this.scanner = new Scanner(System.in);
        this.isMoving = false;
    }

    private void pause(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("⚠️ Прерывание паузы");
        } catch (IllegalArgumentException e) {
            System.out.println("⚠️ Некорректное время паузы: " + milliseconds + " мс");
        }
    }

    public void start() {
        try {
            while (true) {
                showMainMenu();
                int choice = getIntInput("Выберите действие: ");

                switch (choice) {
                    case 1:
                        createTransport();
                        break;
                    case 2:
                        if (currentTransport != null && !currentTransport.isCrashed()) {
                            manageTransport();
                        } else if (currentTransport != null) {
                            System.out.println("Транспорт разбит! Создайте новый.");
                        } else {
                            System.out.println("Сначала создайте транспорт!");
                        }
                        break;
                    case 3:
                        if (currentTransport != null) {
                            showTransportInfo();
                        } else {
                            System.out.println("Сначала создайте транспорт!");
                        }
                        break;
                    case 4:
                        System.out.println("Выход из программы...");
                        stopMovement();
                        return;
                    default:
                        System.out.println("Неверный выбор! Пожалуйста, выберите от 1 до 4.");
                }
            }
        } catch (Exception e) {
            System.out.println("❌ Критическая ошибка в работе программы: " + e.getMessage());
            System.out.println("Программа будет перезапущена...");
            // Можно добавить логирование ошибки
            restartManager();
        }
    }

    private void restartManager() {
        try {
            stopMovement();
            currentTransport = null;
            start();
        } catch (Exception e) {
            System.out.println("❌ Не удалось перезапустить программу. Завершение работы.");
        }
    }

    private void showMainMenu() {
        System.out.println("\n=== ГЛАВНОЕ МЕНЮ ===");
        System.out.println("1. Создать новый транспорт");
        System.out.println("2. Управлять текущим транспортом");
        System.out.println("3. Показать информацию о транспорте");
        System.out.println("4. Выход");
        System.out.println("====================");
    }

    private void createTransport() {
        try {
            System.out.println("\n=== ВЫБОР ТРАНСПОРТА ===");
            System.out.println("1. Автомобиль");
            System.out.println("2. Самолет");
            System.out.println("3. Корабль");
            System.out.println("4. Велосипед");
            System.out.println("5. Мотоцикл");
            System.out.println("6. Назад");
            System.out.println("=======================");

            int choice = getIntInput("Выберите тип транспорта: ");

            if (choice == 6) return;

            stopMovement();

            if (choice < 1 || choice > 5) {
                System.out.println("❌ Неверный выбор транспорта! Пожалуйста, выберите от 1 до 6.");
                return;
            }

            currentTransport = TransportFactory.createTransport(
                    TransportType.values()[choice - 1]
            );
            System.out.println("✅ Транспорт создан: " + currentTransport.getName());

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("❌ Неверный выбор транспорта! Пожалуйста, выберите от 1 до 6.");
        } catch (Exception e) {
            System.out.println("❌ Ошибка при создании транспорта: " + e.getMessage());
        }
    }

    private void manageTransport() {
        try {
            while (true) {
                System.out.println("\n=== УПРАВЛЕНИЕ ТРАНСПОРТОМ ===");

                if (currentTransport instanceof Bicycle) {
                    System.out.println("1. Подготовить к движению");
                    System.out.println("2. Начать движение (крутить педали)");
                    System.out.println("3. Остановиться");
                    System.out.println("4. Назад в главное меню");
                } else if (currentTransport instanceof Airplane) {
                    Airplane airplane = (Airplane) currentTransport;
                    System.out.println("1. Запустить двигатель");
                    System.out.println("2. Начать движение/Набрать высоту");
                    if (airplane.getCurrentAltitude() > 500) {
                        System.out.println("3. Начать снижение");
                    } else if (airplane.getCurrentAltitude() > 0) {
                        System.out.println("3. Выполнить посадку");
                    } else {
                        System.out.println("3. Остановиться");
                    }
                    System.out.println("4. Остановить двигатель");
                    System.out.println("5. Назад в главное меню");
                } else {
                    System.out.println("1. Запустить двигатель");
                    System.out.println("2. Начать движение");
                    System.out.println("3. Остановиться");
                    System.out.println("4. Остановить двигатель");
                    System.out.println("5. Назад в главное меню");
                }

                System.out.println("=============================");

                int choice = getIntInput("Выберите действие: ");

                boolean shouldReturn = handleTransportAction(choice);
                if (shouldReturn) return;
            }
        } catch (Exception e) {
            System.out.println("❌ Ошибка в управлении транспортом: " + e.getMessage());
        }
    }

    private boolean handleTransportAction(int choice) {
        try {
            switch (choice) {
                case 1:
                    startEngine();
                    break;
                case 2:
                    startMovement();
                    break;
                case 3:
                    handleStopAction();
                    break;
                case 4:
                    if (currentTransport instanceof Bicycle) {
                        return true;
                    } else {
                        stopEngine();
                    }
                    break;
                case 5:
                    if (!(currentTransport instanceof Bicycle)) {
                        return true;
                    } else {
                        System.out.println("❌ Неверный выбор! Пожалуйста, выберите от 1 до 4.");
                    }
                    break;
                default:
                    System.out.println("❌ Неверный выбор! Пожалуйста, выберите доступные опции.");
            }
        } catch (Exception e) {
            System.out.println("❌ Ошибка при выполнении действия: " + e.getMessage());
        }
        return false;
    }

    private void handleStopAction() {
        try {
            if (currentTransport instanceof Airplane) {
                Airplane airplane = (Airplane) currentTransport;
                if (airplane.getCurrentAltitude() > 500) {
                    stopMovement();
                    airplane.startDescent();
                } else if (airplane.getCurrentAltitude() > 0) {
                    stopMovement();
                    airplane.performLanding();
                } else {
                    currentTransport.stop();
                    pause(2000);
                }
            } else {
                stopMovement();
            }
        } catch (Exception e) {
            System.out.println("❌ Ошибка при остановке: " + e.getMessage());
        }
    }

    private void startEngine() {
        try {
            if (currentTransport.isEngineRunning()) {
                if (currentTransport instanceof Bicycle) {
                    System.out.println("ℹ️ Велосипед уже готов к движению!");
                } else {
                    System.out.println("ℹ️ Двигатель уже запущен!");
                }
                return;
            }

            currentTransport.startEngine();
        } catch (Exception e) {
            System.out.println("❌ Ошибка при запуске двигателя: " + e.getMessage());
        }
    }

    private void stopEngine() {
        try {
            if (!currentTransport.isEngineRunning()) {
                System.out.println("ℹ️ Двигатель уже остановлен!");
                return;
            }

            if (currentTransport instanceof Airplane) {
                Airplane airplane = (Airplane) currentTransport;
                if (airplane.getCurrentAltitude() > 0) {
                    currentTransport.stopEngine();
                    return;
                }
            }

            stopMovement();
            currentTransport.stopEngine();
        } catch (Exception e) {
            System.out.println("❌ Ошибка при остановке двигателя: " + e.getMessage());
        }
    }

    private void startMovement() {
        try {
            if (isMoving) {
                System.out.println("ℹ️ Транспорт уже движется!");
                return;
            }

            if (!currentTransport.isEngineRunning()) {
                System.out.println("❌ Сначала запустите двигатель!");
                return;
            }

            if (currentTransport.isCrashed()) {
                System.out.println("❌ Транспорт разбит! Движение невозможно.");
                return;
            }

            currentTransport.move();
            isMoving = true;

            movementThread = new Thread(() -> {
                try {
                    while (isMoving && !currentTransport.isCrashed() && !Thread.currentThread().isInterrupted()) {
                        Thread.sleep(1000);

                        double speed = currentTransport.getMaxSpeed() / 3.6;
                        currentTransport.updateDistance(speed / 1000);

                        if (currentTransport instanceof Airplane && currentTransport.isEngineRunning()) {
                            Airplane airplane = (Airplane) currentTransport;
                            airplane.updateAltitude(5);

                            System.out.printf("✈️ Высота: %.0f м | Пройдено: %.1f км%n",
                                    airplane.getCurrentAltitude(),
                                    currentTransport.getDistanceTraveled());
                        } else {
                            System.out.printf("🛞 Пройдено: %.1f км%n", currentTransport.getDistanceTraveled());
                        }
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.out.println("⚠️ Поток движения прерван");
                } catch (Exception e) {
                    System.out.println("❌ Ошибка в потоке движения: " + e.getMessage());
                }
            });

            movementThread.start();
            System.out.println("✅ Движение начато");

        } catch (Exception e) {
            System.out.println("❌ Ошибка при начале движения: " + e.getMessage());
            isMoving = false;
        }
    }

    private void stopMovement() {
        try {
            if (!isMoving) {
                return;
            }

            isMoving = false;
            if (movementThread != null) {
                movementThread.interrupt();
                try {
                    movementThread.join(2000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.out.println("⚠️ Прерывание при остановке движения");
                }
            }

            if (currentTransport != null) {
                currentTransport.stop();
            }
            System.out.println("✅ Движение остановлено");

            if (currentTransport instanceof Airplane && currentTransport.isEngineRunning()) {
                Airplane airplane = (Airplane) currentTransport;
                if (airplane.getCurrentAltitude() > 0) {
                    System.out.println("✈️ Самолет продолжает полет на высоте " +
                            String.format("%.0f", airplane.getCurrentAltitude()) + " м");
                }
            }
        } catch (Exception e) {
            System.out.println("❌ Ошибка при остановке движения: " + e.getMessage());
        }
    }

    private void showTransportInfo() {
        try {
            System.out.println("\n=== ИНФОРМАЦИЯ О ТРАНСПОРТЕ ===");
            System.out.println(currentTransport.getInfo());
            System.out.println("===============================");
        } catch (Exception e) {
            System.out.println("❌ Ошибка при получении информации о транспорте: " + e.getMessage());
        }
    }

    private int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                if (input.isEmpty()) {
                    System.out.println("❌ Ввод не может быть пустым! Пожалуйста, введите число.");
                    continue;
                }
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("❌ Пожалуйста, введите корректное число!");
            } catch (Exception e) {
                System.out.println("❌ Ошибка ввода: " + e.getMessage());
            }
        }
    }
}