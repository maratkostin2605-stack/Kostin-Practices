package practice08;

public class SecurityTerminal {
    public final String generateAuthHash(String user) {
        String safeUser = (user == null) ? "" : user;
        return "AUTH-SHA-" + safeUser.toUpperCase();
    }

    public String getWelcomeBanner() {
        return "Стандартний термінал безпеки";
    }
}
