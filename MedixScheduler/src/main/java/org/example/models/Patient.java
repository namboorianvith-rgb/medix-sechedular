package org.models;

public class Patient {
    private final String name;
    private final int age;
    private final String severity;
    private int waitTime = 0;

    public Patient(String name, int age, String severity) {
        this.name = name;
        this.age = age;
        this.severity = severity;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public String getSeverity() { return severity; }
    public int getWaitTime() { return waitTime; }

    public void increaseWait() { waitTime++; }

    @Override
    public String toString() {
        return name + " (" + severity + ", wait " + waitTime + "m)";
    }
}
