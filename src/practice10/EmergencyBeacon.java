package practice10;

public class EmergencyBeacon implements AcousticSignal, OpticalSignal {
    @Override
    public String emitAlert() {
        return AcousticSignal.super.emitAlert() + " + " + OpticalSignal.super.emitAlert();
    }
}
