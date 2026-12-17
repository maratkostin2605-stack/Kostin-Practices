package practice08;

import java.util.Locale;

public class ProEsportsPlayer extends Gamer {
    private String teamName;
    private double prizeMoneyUSD;
    private int tournamentsWon;

    public ProEsportsPlayer(String nickname, int hoursPlayed, String teamName,
                            double prizeMoneyUSD, int tournamentsWon) {
        super(nickname, hoursPlayed);
        this.teamName = teamName;
        this.prizeMoneyUSD = Math.max(0.0, prizeMoneyUSD);
        this.tournamentsWon = Math.max(0, tournamentsWon);
    }

    public double getAveragePrizePerWin() {
        if (tournamentsWon <= 0) {
            return 0.0;
        }
        return prizeMoneyUSD / tournamentsWon;
    }

    public String getTeamName() {
        return teamName;
    }

    public double getPrizeMoneyUSD() {
        return prizeMoneyUSD;
    }

    public int getTournamentsWon() {
        return tournamentsWon;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "ProEsportsPlayer{%s, team='%s', prizeMoneyUSD=%.2f, won=%d, avgPerWin=%.2f}",
                super.toString(), teamName, prizeMoneyUSD, tournamentsWon, getAveragePrizePerWin());
    }
}
