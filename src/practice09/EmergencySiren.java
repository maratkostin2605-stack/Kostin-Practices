package practice09;

public class EmergencySiren {
    private boolean sounding;

    public EmergencySiren() {
        this.sounding = false;
    }

    public void activate() {
        this.sounding = true;
    }

    public void deactivate() {
        this.sounding = false;
    }

    public boolean isSounding() {
        return sounding;
    }

    @Override
    public String toString() {
        return "EmergencySiren{sounding=" + sounding + "}";
    }
}
