/**
 * @author user
 **/
public class EntierNaturel {
    private int val;
    public EntierNaturel(int val) throws NombreNegatifException {
        this.val = val;
        if (val < 0) {
            throw new NombreNegatifException("Argument est négative",this.val);
        }

    }

    public int getVal() {
        return val;
    }

    public void setVal(int val) throws NombreNegatifException {
        this.val = val;
        if (val < 0) {
            throw new NombreNegatifException("Argument est négative",this.val);
        }

    }
    public void decrementer() {
        if (--this.val < 0) {
            throw new NombreNegatifException("val est négative",this.val);
        }
    }
}
