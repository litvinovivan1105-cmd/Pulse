package ru.pulse.client.setting;

public final class NumberSetting extends Setting<Double> {
    private final double min, max, step;
    public NumberSetting(String name, String description, double value, double min, double max, double step) {
        super(name, description, value);
        if (min > max || step <= 0) throw new IllegalArgumentException("Invalid number setting bounds");
        this.min = min; this.max = max; this.step = step;
        setValue(value);
    }
    public double getMin() { return min; }
    public double getMax() { return max; }
    public double getStep() { return step; }
    @Override protected Double validate(Double value) {
        if (value == null || !Double.isFinite(value)) return min;
        double bounded = Math.max(min, Math.min(max, value));
        return Math.max(min, Math.min(max, min + Math.round((bounded - min) / step) * step));
    }
    public void increase() { setValue(getValue() + step); }
    public void decrease() { setValue(getValue() - step); }
}
