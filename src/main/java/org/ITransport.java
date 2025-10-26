package org;

public interface ITransport {
    String getName();
    TransportType getType();
    int getMaxSpeed();
    boolean isEngineRunning();
    boolean isCrashed();
    double getDistanceTraveled();

    void startEngine();
    void stopEngine();
    void move();
    void stop();
    void updateDistance(double distance);
    String getInfo();
}