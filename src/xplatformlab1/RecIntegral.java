package xplatformlab1;

import java.io.Serializable;
import java.util.Locale;

public class RecIntegral implements Serializable {

    private static final long serialVersionUID = 1L;
    private static final double MIN_VALUE = 0.000001d;
    private static final double MAX_VALUE = 1000000d;

    private double lowerLimit;
    private double upperLimit;
    private double step;
    private Double result;

    public RecIntegral(double lowerLimit, double upperLimit, double step)
        throws InvalidIntegralDataException {
        this(lowerLimit, upperLimit, step, null);
    }

    public RecIntegral(double lowerLimit, double upperLimit, double step, Double result)
        throws InvalidIntegralDataException {
        validateRange(lowerLimit, upperLimit, step);
        this.lowerLimit = lowerLimit;
        this.upperLimit = upperLimit;
        this.step = step;
        this.result = result;
    }

    public static RecIntegral fromStrings(String lowerLimit, String upperLimit, String step)
        throws InvalidIntegralDataException {
        return fromStrings(lowerLimit, upperLimit, step, null);
    }

    public static RecIntegral fromStrings(String lowerLimit, String upperLimit, String step, Double result)
        throws InvalidIntegralDataException {
        return new RecIntegral(
            parseValue(lowerLimit, "нижний предел"),
            parseValue(upperLimit, "верхний предел"),
            parseValue(step, "шаг"),
            result
        );
    }

    public static RecIntegral fromTextLine(String line) throws InvalidIntegralDataException {
        String[] parts = line.split(";");
        if (parts.length != 4) {
            throw new InvalidIntegralDataException("Строка файла имеет некорректный формат.");
        }

        Double parsedResult = "-".equals(parts[3]) ? null : parseValue(parts[3], "результат");
        return fromStrings(parts[0], parts[1], parts[2], parsedResult);
    }

    public String toTextLine() {
        return String.format(
            Locale.US,
            "%s;%s;%s;%s",
            lowerLimit,
            upperLimit,
            step,
            hasResult() ? Double.toString(result) : "-"
        );
    }

    public static void validateRange(double lowerLimit, double upperLimit, double step)
        throws InvalidIntegralDataException {
        validateSingleValue(lowerLimit, "нижний предел");
        validateSingleValue(upperLimit, "верхний предел");
        validateSingleValue(step, "шаг");
    }

    private static double parseValue(String rawValue, String fieldName)
        throws InvalidIntegralDataException {
        try {
            double value = Double.parseDouble(rawValue.trim().replace(',', '.'));
            validateSingleValue(value, fieldName);
            return value;
        } catch (NumberFormatException ex) {
            throw new InvalidIntegralDataException(
                "Поле \"" + fieldName + "\" должно содержать число в диапазоне от 0.000001 до 1000000."
            );
        }
    }

    private static void validateSingleValue(double value, String fieldName)
        throws InvalidIntegralDataException {
        if (Double.isNaN(value) || Double.isInfinite(value) || value < MIN_VALUE || value > MAX_VALUE) {
            throw new InvalidIntegralDataException(
                "Поле \"" + fieldName + "\" должно содержать число в диапазоне от 0.000001 до 1000000."
            );
        }
    }

    public double getLowerLimit() {
        return lowerLimit;
    }

    public double getUpperLimit() {
        return upperLimit;
    }

    public void setLowerLimit(double lowerLimit) throws InvalidIntegralDataException {
        validateRange(lowerLimit, upperLimit, step);
        this.lowerLimit = lowerLimit;
    }

    public void setUpperLimit(double upperLimit) throws InvalidIntegralDataException {
        validateRange(lowerLimit, upperLimit, step);
        this.upperLimit = upperLimit;
    }

    public double getStep() {
        return step;
    }

    public void setStep(double step) throws InvalidIntegralDataException {
        validateRange(lowerLimit, upperLimit, step);
        this.step = step;
    }

    public double getResult() {
        return result == null ? 0.0 : result;
    }

    public Double getOptionalResult() {
        return result;
    }

    public boolean hasResult() {
        return result != null;
    }

    public void setResult(double result) {
        this.result = result;
    }

    public void clearResult() {
        this.result = null;
    }
}
