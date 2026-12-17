package practice09;

import java.util.Locale;

public class ZipCompressor extends AbstractCompressor {
    public ZipCompressor() {
        super("ZIP");
    }

    @Override
    public int estimateCompressedSize(int originalSizeBytes) {
        if (originalSizeBytes <= 0) {
            return 0;
        }
        return (int) Math.round(originalSizeBytes * 0.55);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "ZipCompressor{alg='%s'}", getAlgorithmName());
    }
}
