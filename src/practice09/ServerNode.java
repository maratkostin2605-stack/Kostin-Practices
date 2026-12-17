package practice09;

public class ServerNode {
    private final String ipAddress;
    private final int totalRamGb;
    private int usedRamGb;
    private boolean online;

    public ServerNode(String ipAddress, int totalRamGb, int usedRamGb, boolean online) {
        this.ipAddress = (ipAddress == null || ipAddress.isBlank()) ? "127.0.0.1" : ipAddress.trim();
        this.totalRamGb = Math.max(1, totalRamGb);
        this.usedRamGb = Math.max(0, Math.min(this.totalRamGb, usedRamGb));
        this.online = online;
    }

    public int getFreeRamGb() {
        return Math.max(0, totalRamGb - usedRamGb);
    }

    public boolean allocateRam(int requiredGb) {
        if (!online || requiredGb <= 0 || getFreeRamGb() < requiredGb) {
            return false;
        }
        this.usedRamGb += requiredGb;
        return true;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public int getTotalRamGb() {
        return totalRamGb;
    }

    public int getUsedRamGb() {
        return usedRamGb;
    }

    public boolean isOnline() {
        return online;
    }

    @Override
    public String toString() {
        return "ServerNode{ip='" + ipAddress + "', ram=" + usedRamGb + "/" + totalRamGb +
                " GB (free " + getFreeRamGb() + " GB), online=" + online + "}";
    }
}
