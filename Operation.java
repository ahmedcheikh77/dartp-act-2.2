package tp2;
import java.io.Serializable;

public class Operation implements Serializable {
    private static final long serialVersionUID = 1L;

    private String sign;   
    private int entier1;
    private int entier2;

    public Operation(String sign, int entier1, int entier2) {
        this.sign = sign;
        this.entier1 = entier1;
        this.entier2 = entier2;
    }

    // Getters et Setters
    public String getSign() {
        return sign;
    }

    public void setSign(String sign) {
        this.sign = sign;
    }

    public int getEntier1() {
        return entier1;
    }

    public void setEntier1(int entier1) {
        this.entier1 = entier1;
    }

    public int getEntier2() {
        return entier2;
    }

    public void setEntier2(int entier2) {
        this.entier2 = entier2;
    }
}
