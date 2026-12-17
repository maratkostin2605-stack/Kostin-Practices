package practice07;

public class Computer {
    private String title;
    private Processor cpu;
    private Memory ram;
    private double casePrice;

    public Computer(String title, Processor cpu, Memory ram, double casePrice) {
        this.title = title;
        this.cpu = cpu;
        this.ram = ram;
        this.casePrice = casePrice;
    }

    public double calculateTotalPrice() {
        double cpuPrice = (cpu != null) ? cpu.getPrice() : 0.0;
        double ramPrice = (ram != null) ? ram.getPrice() : 0.0;
        return cpuPrice + ramPrice + casePrice;
    }

    public void upgradeMemory(Memory newRam) {
        this.ram = newRam;
        int newSize = (newRam != null) ? newRam.getSizeGB() : 0;
        System.out.println("Апгрейд пам'яті для " + title + ": встановлено " + newSize + " ГБ");
    }

    public void printSpecs() {
        String cpuInfo = (cpu != null) ? (cpu.getModel() + " " + cpu.getFrequencyGHz() + " ГГц") : "немає";
        String ramInfo = (ram != null) ? (ram.getSizeGB() + " ГБ @ " + ram.getFrequencyMHz() + " МГц") : "немає";
        System.out.println("ПК: " + title +
                " | Процесор: " + cpuInfo +
                " | ОЗП: " + ramInfo +
                " | Ціна: " + calculateTotalPrice());
    }

    public String getTitle() {
        return title;
    }

    public Processor getCpu() {
        return cpu;
    }

    public Memory getRam() {
        return ram;
    }

    public double getCasePrice() {
        return casePrice;
    }
}
