package practice10;

public interface OpticalSignal {
    default String emitAlert() {
        return "Стробоскопічний маячок";
    }
}
