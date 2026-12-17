package practice08;

public class CustomTerminal extends SecurityTerminal {
    @Override
    public String getWelcomeBanner() {
        return "Кастомний термінал безпеки";
    }

    public String authorizeUser(String user) {
        return getWelcomeBanner() + " -> " + generateAuthHash(user);
    }
}
