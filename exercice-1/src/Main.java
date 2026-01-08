/**
 * @author user
 **///TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        try {
            EntierNaturel en = new EntierNaturel(1);
            en.setVal(-5);
            System.out.println(en.getVal());
            en.decrementer();
            System.out.println(en.getVal());
            en.decrementer();
        }catch (NombreNegatifException e) {
            System.out.println(e.getMessage());
            System.out.println(e.getVal_erronee());
        }
        System.out.println("end");
    }
}