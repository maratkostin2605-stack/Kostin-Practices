package practice08;

import java.util.Locale;

public class TeamLead extends Developer {
    private Developer[] teamMembers;
    private int memberCount;

    public TeamLead(String name, double salary, String programmingLanguage, int maxTeamSize) {
        super(name, salary, programmingLanguage);
        this.teamMembers = new Developer[Math.max(0, maxTeamSize)];
        this.memberCount = 0;
    }

    public void addTeamMember(Developer dev) {
        if (dev == null || memberCount >= teamMembers.length) {
            return;
        }
        teamMembers[memberCount++] = dev;
    }

    public double getTotalTeamBudget() {
        double total = getSalary();
        for (int i = 0; i < memberCount; i++) {
            if (teamMembers[i] != null) {
                total += teamMembers[i].getSalary();
            }
        }
        return total;
    }

    public int getMemberCount() {
        return memberCount;
    }

    @Override
    public String toString() {
        StringBuilder membersList = new StringBuilder("[");
        for (int i = 0; i < memberCount; i++) {
            if (i > 0) {
                membersList.append(", ");
            }
            membersList.append(teamMembers[i].getName())
                    .append(" (").append(teamMembers[i].getProgrammingLanguage()).append(")");
        }
        membersList.append("]");
        return String.format(Locale.US, "TeamLead{%s, teamSize=%d, members=%s, totalBudget=%.2f}",
                super.toString(), memberCount, membersList.toString(), getTotalTeamBudget());
    }
}
