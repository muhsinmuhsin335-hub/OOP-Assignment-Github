package org.example.OOPAssignment;

public class SmartDoorLock {
    private String pinCode;
    private boolean isLocked;
    private int failedAttempts;
    private boolean isBlocked;

    private boolean isValidPin(String pin) {
        if (pin == null || pin.length() != 4) {
            return false;
        }
        for (int i = 0; i < pin.length(); i++) {
            if (!Character.isDigit(pin.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public SmartDoorLock(String pinCode) {
        if (isValidPin(pinCode)) {
            this.pinCode = pinCode;
        } else {
            this.pinCode = "0000";
        }
        this.isLocked = true;
        this.failedAttempts = 0;
        this.isBlocked = false;
    }

    public boolean isLocked() {
        return isLocked;
    }

    public boolean isBlocked() {
        return isBlocked;
    }

    public boolean unlock(String pin) {
        if (isBlocked) {
            return false;
        }
        if (pin != null && pin.equals(pinCode)) {
            isLocked = false;
            failedAttempts = 0;
            return true;
        }
        failedAttempts++;
        if (failedAttempts >= 3) {
            isBlocked = true;
        }
        return false;
    }

    public void lock() {
        isLocked = true;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (isBlocked) {
            return false;
        }
        if (isLocked) {
            return false;
        }
        if (oldPin == null || !oldPin.equals(pinCode)) {
            return false;
        }
        if (!isValidPin(newPin)) {
            return false;
        }
        pinCode = newPin;
        return true;
    }

    public boolean resetLock(String adminKey) {
        if (adminKey != null && adminKey.equals("ADMIN123")) {
            isBlocked = false;
            failedAttempts = 0;
            isLocked = true;
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println("=== Uji Pin ===");
        SmartDoorLock lock = new SmartDoorLock("1234");
        System.out.println(lock.unlock("9999"));
        System.out.println(lock.unlock("8888"));
        System.out.println(lock.unlock("7777"));
        System.out.println(lock.unlock("1234"));
        System.out.println(lock.isBlocked());
        System.out.println(lock.resetLock("ADMIN123"));
        System.out.println(lock.unlock("1234"));
        System.out.println(lock.changePin("1234", "5678"));

        SmartDoorLock l2 = new SmartDoorLock("12ab");
        System.out.println(l2.unlock("0000"));
        System.out.println(l2.changePin("0000", "123"));
        System.out.println(l2.unlock(null));
    }
}