/**
 * @author user
 **/
public class NombreNegatifException extends RuntimeException {
    private int val_erronee;
    public NombreNegatifException(String message, int val) {
        super(message);
        val_erronee = val;
    }
    public int getVal_erronee() {
        return val_erronee;
    }
}
