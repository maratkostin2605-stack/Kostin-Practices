package practice09;

import java.util.Arrays;

public class SignalProcessor {
    private final AbstractFilter[] pipeline;
    private int filterCount;

    public SignalProcessor(int maxFilters) {
        this.pipeline = new AbstractFilter[Math.max(1, maxFilters)];
        this.filterCount = 0;
    }

    public boolean addFilter(AbstractFilter filter) {
        if (filter == null || filterCount >= pipeline.length) {
            return false;
        }
        pipeline[filterCount++] = filter;
        return true;
    }

    public double[] process(double[] signal) {
        if (signal == null || signal.length == 0) {
            return new double[0];
        }
        double[] result = Arrays.copyOf(signal, signal.length);
        for (int f = 0; f < filterCount; f++) {
            for (int i = 0; i < result.length; i++) {
                result[i] = pipeline[f].processSample(result[i]);
            }
        }
        return result;
    }

    public int getFilterCount() {
        return filterCount;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("SignalProcessor{filters=[");
        for (int i = 0; i < filterCount; i++) {
            if (i > 0) {
                sb.append(" -> ");
            }
            sb.append(pipeline[i]);
        }
        sb.append("]}");
        return sb.toString();
    }
}
