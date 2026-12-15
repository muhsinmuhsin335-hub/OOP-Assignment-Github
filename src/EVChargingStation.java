package org.example.OOPAssignment;

public class EVChargingStation {
    private String stationId;
    private double maxCapacityKw;
    private double currentPowerKw;
    private boolean isActive;

    public EVChargingStation(String stationId, double maxCapacityKw) {
        if (stationId == null || stationId.trim().isEmpty()){
            this.stationId = "STATION-001";
        } else {
            this.stationId = stationId;
        }

        if (maxCapacityKw <= 0.0) {
            this.maxCapacityKw = 50.0;
        } else {
            this.maxCapacityKw = maxCapacityKw;
        }
            this.currentPowerKw = 0.0;
            this.isActive = true;
        }

    public String getStationId() {
        return stationId;
    }

    public double getMaxCapacityKw() {
        return maxCapacityKw;
    }

    public double getCurrentPowerKw() {
        return currentPowerKw;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        this.isActive = active;
        if (!active) {
            this.currentPowerKw = 0.0; // pengisian otomatis berhenti
        }
    }

    public boolean startCharging(double requestedKw) {
        if (isActive && requestedKw > 0.0 && requestedKw <= maxCapacityKw) {
            this.currentPowerKw = requestedKw;
            return true;
        }
        return false;
    }

    public double stopCharging() {
        double stopped = this.currentPowerKw;
        this.currentPowerKw = 0.0;
        return stopped;
    }

    public static void main(String[] args) {
        EVChargingStation station = new EVChargingStation("FAST-EV-01", 100.0);
        System.out.println(station.startCharging(120.0)); // false
        System.out.println(station.startCharging(60.0));  // true
        System.out.println(station.getCurrentPowerKw());  // 60.0
        System.out.println(station.stopCharging());       // 60.0
        System.out.println(station.getCurrentPowerKw());  // 0.0
        System.out.println(station.startCharging(80.0));  // true
        station.setActive(false);
        System.out.println(station.getCurrentPowerKw());  // 0.0
        System.out.println(station.startCharging(50.0));  // false

        EVChargingStation s2 = new EVChargingStation("   ", -10);
        System.out.println(s2.getStationId() + " | " + s2.getMaxCapacityKw()); // STATION-001 | 50.0
    }
}


