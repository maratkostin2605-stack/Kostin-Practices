package practice09;

import java.util.Locale;

public class UltraLzmaCompressor extends AbstractCompressor {
    public UltraLzmaCompressor() {
        super("UltraLZMA");
    }

    @Override
    public int estimateCompressedSize(int originalSizeBytes) {
        if (originalSizeBytes <= 0) {
            return 0;
        }
        int payload = (int) Math.round(originalSizeBytes * 0.30);
        return payload + 128;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "UltraLzmaCompressor{alg='%s'}", getAlgorithmName());
    }
}
