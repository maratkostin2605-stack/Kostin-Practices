package practice09;

import java.util.Locale;

public abstract class AbstractCompressor {
    private final String algorithmName;

    public AbstractCompressor(String algorithmName) {
        this.algorithmName = (algorithmName == null || algorithmName.isBlank()) ? "Архіватор" : algorithmName.trim();
    }

    public abstract int estimateCompressedSize(int originalSizeBytes);

    public double getCompressionRatio(int originalSizeBytes) {
        if (originalSizeBytes <= 0) {
            return 0.0;
        }
        int compressed = estimateCompressedSize(originalSizeBytes);
        double savedBytes = Math.max(0, originalSizeBytes - compressed);
        return (savedBytes / originalSizeBytes) * 100.0;
    }

    public String getAlgorithmName() {
        return algorithmName;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "AbstractCompressor{alg='%s'}", algorithmName);
    }
}
