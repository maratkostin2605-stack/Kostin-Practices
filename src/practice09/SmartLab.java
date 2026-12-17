package practice09;

public class SmartLab {
    private final String labName;
    private final EmergencySiren siren;
    private final AbstractSensor[] sensors;
    private int sensorCount;

    public SmartLab(String labName, int maxSensors) {
        this.labName = (labName == null || labName.isBlank()) ? "Автономна лабораторія" : labName.trim();
        this.siren = new EmergencySiren();
        this.sensors = new AbstractSensor[Math.max(1, maxSensors)];
        this.sensorCount = 0;
    }

    public boolean addSensor(AbstractSensor sensor) {
        if (sensor == null || sensorCount >= sensors.length) {
            return false;
        }
        sensors[sensorCount++] = sensor;
        return true;
    }

    public void runDiagnostics() {
        boolean anyAlarm = false;
        StringBuilder report = new StringBuilder();
        report.append("=== ДІАГНОСТИКА ЛАБОРАТОРІЇ '").append(labName).append("' ===").append(System.lineSeparator());
        for (int i = 0; i < sensorCount; i++) {
            boolean triggered = sensors[i].isAlarmTriggered();
            if (triggered) {
                anyAlarm = true;
            }
            report.append("  ").append(i + 1).append(". ").append(sensors[i]).append(System.lineSeparator());
        }
        if (anyAlarm) {
            siren.activate();
        }
        report.append("Статус сирени: ").append(siren);
        System.out.println(report);
    }

    public EmergencySiren getSiren() {
        return siren;
    }
}
