package xplatformlab1;

public class InvalidRangeException extends Exception {
    private final double errVal;

    public InvalidRangeException(String message, double value) {
        super(message);
        this.errVal = value;
    }

    public double getErrVal() {
        return errVal;
    }
}
