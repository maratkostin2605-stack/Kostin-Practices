package practice07;

public class SmartBulb {
    private int brightness;
    private int colorTemp;
    private boolean isOn;

    public SmartBulb(int brightness, int colorTemp, boolean isOn) {
        if (brightness < 0) {
            this.brightness = 0;
        } else if (brightness > 100) {
            this.brightness = 100;
        } else {
            this.brightness = brightness;
        }

        if (colorTemp < 2700) {
            this.colorTemp = 2700;
        } else if (colorTemp > 6500) {
            this.colorTemp = 6500;
        } else {
            this.colorTemp = colorTemp;
        }

        this.isOn = isOn;
    }

    public SmartBulb(int brightness) {
        this(brightness, 4000, true);
    }

    public SmartBulb() {
        this(50);
    }

    public void printStatus() {
        System.out.println("Лампочка: увімкнена = " + isOn +
                " | Яскравість = " + brightness + "%" +
                " | Температура = " + colorTemp + " К");
    }
}
