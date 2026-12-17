package practice10;

public interface AcousticSignal {
    default String emitAlert() {
        return "Звукова сирена 110 дБ";
    }
}
