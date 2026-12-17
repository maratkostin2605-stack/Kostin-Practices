package practice09;

import java.util.Locale;

public abstract class AbstractFilter {
    private final String filterName;

    public AbstractFilter(String filterName) {
        this.filterName = (filterName == null || filterName.isBlank()) ? "Фільтр" : filterName.trim();
    }

    public abstract double processSample(double x);

    public String getFilterName() {
        return filterName;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "AbstractFilter{name='%s'}", filterName);
    }
}
