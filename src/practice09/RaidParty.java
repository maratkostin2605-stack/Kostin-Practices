package practice09;

public class RaidParty {
    private final String guildName;
    private final AbstractHeroUnit[] members;
    private int memberCount;

    public RaidParty(String guildName, int capacity) {
        this.guildName = (guildName == null || guildName.isBlank()) ? "Гільдія" : guildName.trim();
        this.members = new AbstractHeroUnit[Math.max(1, capacity)];
        this.memberCount = 0;
    }

    public boolean addMember(AbstractHeroUnit unit) {
        if (unit == null || memberCount >= members.length) {
            return false;
        }
        members[memberCount++] = unit;
        return true;
    }

    public int getTotalCombatPower() {
        int sum = 0;
        for (int i = 0; i < memberCount; i++) {
            sum += members[i].getCombatPower();
        }
        return sum;
    }

    public boolean hasTank() {
        for (int i = 0; i < memberCount; i++) {
            if ("Tank".equalsIgnoreCase(members[i].getRole())) {
                return true;
            }
        }
        return false;
    }

    public boolean isReadyForRaid(int dungeonDifficulty) {
        return hasTank() && getTotalCombatPower() > dungeonDifficulty;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("RaidParty{guild='");
        sb.append(guildName).append("', members=").append(memberCount)
                .append(", totalPower=").append(getTotalCombatPower())
                .append(", hasTank=").append(hasTank()).append("}");
        return sb.toString();
    }
}
